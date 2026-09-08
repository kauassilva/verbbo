package br.com.ast;

import br.com.ast.interfaces.Expression;
import br.com.ast.interfaces.Visitor;

public record Variable(String name) implements Expression {

    @Override
    public <R> R accept(Visitor<R> visitor) {
        return visitor.visitVariable(this);
    }

    @Override
    public String toString() {
        return String.format("Variable[nome=%s]", name);
    }
}
