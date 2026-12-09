package br.com;

import br.com.analisador.AnalisadorLexico;
import br.com.analisador.AnalisadorSemantico;
import br.com.analisador.AnalisadorSintatico;
import br.com.ast.Program;
import br.com.codegen.JavaCodeGenerator;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CompiladorTest {

    @TempDir
    Path saida;

    private String compilar(String fonte) throws Exception {
        var tokens = new AnalisadorLexico(fonte).analisar();
        Program programa = new AnalisadorSintatico(tokens).parse();
        var semantico = new AnalisadorSemantico(false);
        semantico.analisar(programa);
        new JavaCodeGenerator("Teste", saida.toString()).writeJavaFile(programa, semantico.getTabelaSimbolos());
        return Files.readString(saida.resolve("Teste.java"));
    }

    @Test
    void declaraEMostraNumeros() throws Exception {
        String java = compilar("Crie o numero $a valendo 2 e o numero $b valendo 3 e mostre a e b");
        assertTrue(java.contains("public class Teste"));
        assertTrue(java.contains("double a = 2;"));
        assertTrue(java.contains("double b = 3;"));
        assertTrue(java.contains("System.out.println(a);"));
    }

    @Test
    void traduzCondicionalComSenao() throws Exception {
        String java = compilar("""
                Crie o numero $idade valendo 25
                se idade maior ou igual 18 então
                    mostre idade
                senao
                    mostre "Menor de idade"
                """);
        assertTrue(java.contains("if ((idade >= 18))"));
        assertTrue(java.contains("} else {"));
        assertTrue(java.contains("System.out.println(\"Menor de idade\");"));
    }

    @Test
    void traduzLacoEnquanto() throws Exception {
        String java = compilar("""
                Crie o numero $contador valendo 1
                enquanto contador menor ou igual 5 execute {
                    mostre contador
                    contador somando 1
                }
                """);
        assertTrue(java.contains("while ((contador <= 5))"));
        assertFalse(java.contains("enquanto"));
    }

    @Test
    void recusaVariavelNaoDeclarada() {
        assertThrows(Exception.class, () -> compilar("mostre fantasma"));
    }
}
