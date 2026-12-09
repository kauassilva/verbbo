<h1>Verbbo <img src="docs/img/icon.png" alt="" width="44" align="center"></h1>

**O compilador que fala português.** Verbbo é um mini-compilador didático em Java que lê frases em português
quase natural e gera um programa Java equivalente, passando pelas quatro fases clássicas de compilação: análise
léxica, sintática, semântica e geração de código.

![Java 21](https://img.shields.io/badge/Java_21-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=flat-square&logo=apachemaven&logoColor=white)
[![CI](https://github.com/kauassilva/verbbo/actions/workflows/ci.yml/badge.svg)](https://github.com/kauassilva/verbbo/actions/workflows/ci.yml)

**[Página do projeto](https://kauassilva.github.io/verbbo/)**

## Em um exemplo

Entrada (`input/script.txt`):

```text
Crie o numero $idade valendo 25
se idade maior ou igual 18 então
    mostre idade
senao
    mostre "Menor de idade"
```

Saída gerada pelo Verbbo:

```java
public class Maioridade {
    public static void main(String[] args) {
        double idade = 25;
        if ((idade >= 18)) {
            System.out.println(idade);
        } else {
            System.out.println("Menor de idade");
        }
    }
}
```

Em seguida o Verbbo compila o Java gerado com o `javac` e executa o programa.

## Como funciona

```
texto em português ──▶ léxico ──▶ sintático ──▶ semântico ──▶ gerador ──▶ código Java ──▶ javac + execução
                      (tokens)     (AST)       (tabela de      (visitor)
                                                símbolos)
```

| Fase | Classe | O que faz |
|---|---|---|
| Léxica | `analisador/AnalisadorLexico` | Quebra o texto em tokens (`VERBO_CRIAR`, `TIPO_NUMERICO`, `DECLARACAO_VARIAVEL`, `CONECTOR_RUIDO`...) e descarta palavras de ligação |
| Sintática | `analisador/AnalisadorSintatico` | Monta a árvore sintática abstrata (`ast/`) a partir dos tokens |
| Semântica | `analisador/AnalisadorSemantico` | Confere declarações e tipos e monta a tabela de símbolos com escopos |
| Geração | `codegen/JavaCodeGenVisitor` | Percorre a AST (padrão Visitor) e escreve o código Java |

## A linguagem

| Recurso | Exemplo |
|---|---|
| Declarar número | `Crie o numero $x valendo 10` ou `Crie numero $x 10` |
| Declarar texto | `Crie a mensagem $msg valendo "Olá Mundo"` |
| Encadear comandos | `Crie o numero $a valendo 2 e o numero $b valendo 3 e mostre a e b` |
| Mostrar | `mostre x` (ou outro verbo do grupo "mostrar") |
| Condicional | `se idade maior ou igual 18 então mostre idade senao mostre "Menor"` |
| Laço | `enquanto contador menor ou igual 5 execute { mostre contador  contador somando 1 }` |

- Variáveis são declaradas com `$` (`$idade`) e usadas sem ele (`idade`).
- Comparadores são escritos por extenso: `maior`, `menor`, `igual`, `maior ou igual`...
- `execute` e `repita` são opcionais depois da condição do `enquanto`. Condicionais e laços aceitam blocos em várias linhas.

## Rodando

Requisitos: JDK 21 e Maven.

```bash
mvn package                                   # gera target/verbbo-1.3-SNAPSHOT.jar
java -jar target/verbbo-1.3-SNAPSHOT.jar input/script.txt
```

O programa pergunta o nome da classe a gerar e se deve ligar o **modo debug**, que mostra os tokens, a AST e a
tabela de símbolos de cada fase. Sem argumento, ele lê o primeiro arquivo da pasta `input/`. O `.java` gerado e uma
cópia em `.txt` vão para a Área de Trabalho (ou para `output/`, se ela não existir).

### Testes

```bash
mvn test
```

## Equipe

Projeto em grupo da faculdade (Anhembi Morumbi). Veja quem participou na
[lista de colaboradores](https://github.com/kauassilva/verbbo/graphs/contributors).
