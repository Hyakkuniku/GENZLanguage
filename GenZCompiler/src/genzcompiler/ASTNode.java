/*
 * Click nbfs://SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nibh://SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package genzcompiler;

import java.util.List;
import java.util.ArrayList;

public abstract class ASTNode {
    // Base class for all AST nodes
}

class AssignmentNode extends ASTNode {
    private final String varName;
    private final ExpressionNode value;
    private final boolean isInteger; // true for noDeci, false for yesDeci or tea (string)

    public AssignmentNode(String varName, ExpressionNode value, boolean isInteger) {
        this.varName = varName;
        this.value = value;
        this.isInteger = isInteger;
    }

    public String getVarName() {
        return varName;
    }

    public ExpressionNode getValue() {
        return value;
    }

    public boolean isInteger() {
        return isInteger;
    }
}

class SpillNode extends ASTNode {
    private final ExpressionNode expression;

    public SpillNode(ExpressionNode expression) {
        this.expression = expression;
    }

    public ExpressionNode getExpression() {
        return expression;
    }
}

class VibeWithNode extends ASTNode {
    private final List<ExpressionNode> operands;

    public VibeWithNode(List<ExpressionNode> operands) {
        this.operands = new ArrayList<>(operands);
    }

    public List<ExpressionNode> getOperands() {
        return operands;
    }
}

class SaylessNode extends ASTNode {
    // Represents a sayless statement that outputs a newline
}

abstract class ExpressionNode extends ASTNode {
    // Base class for expressions (literals, variables, operations)
}

class NumberNode extends ExpressionNode {
    private final String value;
    private final boolean isInteger;

    public NumberNode(String value, boolean isInteger) {
        this.value = value;
        this.isInteger = isInteger;
    }

    public String getValue() {
        return value;
    }

    public boolean isInteger() {
        return isInteger;
    }
}

class VariableNode extends ExpressionNode {
    private final String varName;

    public VariableNode(String varName) {
        this.varName = varName;
    }

    public String getVarName() {
        return varName;
    }
}

class StringNode extends ExpressionNode {
    private final String value;

    public StringNode(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}

class BinaryOperationNode extends ExpressionNode {
    private final ExpressionNode left;
    private final ExpressionNode right;
    private final Token.TokenType operator;

    public BinaryOperationNode(ExpressionNode left, ExpressionNode right, Token.TokenType operator) {
        this.left = left;
        this.right = right;
        this.operator = operator;
    }

    public ExpressionNode getLeft() {
        return left;
    }

    public ExpressionNode getRight() {
        return right;
    }

    public Token.TokenType getOperator() {
        return operator;
    }
}