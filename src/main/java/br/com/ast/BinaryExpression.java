package br.com.ast;

import br.com.ast.interfaces.Expression;
import br.com.ast.interfaces.Visitor;
import br.com.token.Token;

public record BinaryExpression(Expression left, Token operator, Expression right) implements Expression {

    @Override
    public <R> R accept(Visitor<R> visitor) {
        return visitor.visitBinaryExpression(this);
    }

    @Override
    public String toString() {
        return String.format("Binary[left=%s, op=%s, right=%s]", left, operator != null ? operator.getValor() : "?", right);
    }
}

