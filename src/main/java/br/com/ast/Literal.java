package br.com.ast;

import br.com.ast.interfaces.Expression;
import br.com.ast.interfaces.Visitor;

public class Literal implements Expression {
    private final Object value;

    public Literal(Object value) {
        if (!(value instanceof Integer || value instanceof Double
                || value instanceof String || value instanceof Boolean)) {
            throw new IllegalArgumentException("Tipo de literal não suportado: " + value.getClass());
        }
        this.value = value;
    }

    @Override
    public <R> R accept(Visitor<R> visitor) {
        return visitor.visitLiteral(this);
    }

    @Override
    public String toString() {
        if (value instanceof String) {
            return String.format("Literal[\"%s\"]", value);
        }
        return String.format("Literal[%s]", value);
    }

    public Object getValue() {
        return value;
    }
}
