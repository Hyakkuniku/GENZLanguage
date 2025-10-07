/*
 * Click nbfs://SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nibh://SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package genzcompiler;
import java.util.ArrayList;
import java.util.List;

public class Parser {
    private final List<Token> tokens;
    private int pos = 0;

    public Parser(List<Token> tokens) {
        this.tokens = tokens;
    }

    public List<ASTNode> parse() {
        List<ASTNode> nodes = new ArrayList<>();
        while (pos < tokens.size()) {
            if (tokens.get(pos).type == Token.TokenType.TEA || tokens.get(pos).type == Token.TokenType.NODECI || tokens.get(pos).type == Token.TokenType.YESDECI) {
                ASTNode node = parseAssignment();
                if (node != null) {
                    nodes.add(node);
                } else {
                    System.err.println("Parsing error at position " + pos);
                    return nodes;
                }
            } else if (tokens.get(pos).type == Token.TokenType.SPILL) {
                ASTNode node = parseSpillStatement();
                if (node != null) {
                    nodes.add(node);
                } else {
                    System.err.println("Parsing error at position " + pos);
                    return nodes;
                }
            } else if (tokens.get(pos).type == Token.TokenType.SAYLESS) {
                ASTNode node = parseSaylessStatement();
                if (node != null) {
                    nodes.add(node);
                } else {
                    System.err.println("Parsing error at position " + pos);
                    return nodes;
                }
            } else {
                System.err.println("Unexpected token: " + tokens.get(pos).value);
                return nodes;
            }
        }
        return nodes;
    }

    private ASTNode parseAssignment() {
        boolean isInteger = false;
        boolean isFloat = false;
        if (tokens.get(pos).type == Token.TokenType.NODECI) {
            isInteger = true;
        } else if (tokens.get(pos).type == Token.TokenType.YESDECI) {
            isFloat = true;
        }
        pos++; // Skip 'tea', 'noDeci', or 'yesDeci'
        if (pos < tokens.size() && tokens.get(pos).type == Token.TokenType.IDENTIFIER) {
            String varName = tokens.get(pos).value;
            pos++; // Skip identifier
            if (pos < tokens.size() && tokens.get(pos).type == Token.TokenType.EQUALS) {
                pos++; // Skip equals
                ExpressionNode expr = parseExpression();
                if (expr != null) {
                    if (pos < tokens.size() && tokens.get(pos).type == Token.TokenType.SEMICOLON) {
                        pos++; // Skip semicolon
                        return new AssignmentNode(varName, expr, isInteger && !isFloat);
                    } else {
                        System.err.println("Expected semicolon after assignment");
                        return null;
                    }
                } else {
                    System.err.println("Expected valid expression after equals");
                    return null;
                }
            } else {
                System.err.println("Expected equals after variable name");
                return null;
            }
        } else {
            System.err.println("Expected variable name after tea/noDeci/yesDeci");
            return null;
        }
    }

    private ASTNode parseSpillStatement() {
        pos++; // Skip 'spill'
        if (pos < tokens.size()) {
            List<ExpressionNode> operands = new ArrayList<>();
            ExpressionNode expr = parseExpression();
            if (expr == null) {
                System.err.println("Expected valid expression after spill");
                return null;
            }
            operands.add(expr);
            // Handle chained vibeWith expressions
            while (pos < tokens.size() && tokens.get(pos).type == Token.TokenType.VIBEWITH) {
                pos++; // Skip 'vibeWith'
                expr = parseExpression();
                if (expr != null) {
                    operands.add(expr);
                } else {
                    System.err.println("Expected valid expression after vibeWith");
                    return null;
                }
            }
            if (pos < tokens.size() && tokens.get(pos).type == Token.TokenType.SEMICOLON) {
                pos++; // Skip semicolon
                if (operands.size() > 1) {
                    return new VibeWithNode(operands);
                } else {
                    return new SpillNode(operands.get(0));
                }
            } else {
                System.err.println("Expected semicolon after spill or vibeWith expression");
                return null;
            }
        } else {
            System.err.println("Expected expression after spill");
            return null;
        }
    }

    private ASTNode parseSaylessStatement() {
        pos++; // Skip 'sayless'
        return new SaylessNode();
    }

    private ExpressionNode parseExpression() {
        return parseAdditiveExpression();
    }

    private ExpressionNode parseAdditiveExpression() {
        ExpressionNode left = parseMultiplicativeExpression();
        if (left == null) {
            return null;
        }
        while (pos < tokens.size() && (tokens.get(pos).type == Token.TokenType.PLUS || tokens.get(pos).type == Token.TokenType.MINUS)) {
            Token.TokenType operator = tokens.get(pos).type;
            pos++; // Skip operator
            ExpressionNode right = parseMultiplicativeExpression();
            if (right == null) {
                System.err.println("Expected expression after " + operator);
                return null;
            }
            left = new BinaryOperationNode(left, right, operator);
        }
        return left;
    }

    private ExpressionNode parseMultiplicativeExpression() {
        ExpressionNode left = parsePrimaryExpression();
        if (left == null) {
            return null;
        }
        while (pos < tokens.size() && (tokens.get(pos).type == Token.TokenType.MULTIPLY || tokens.get(pos).type == Token.TokenType.DIVIDE)) {
            Token.TokenType operator = tokens.get(pos).type;
            pos++; // Skip operator
            ExpressionNode right = parsePrimaryExpression();
            if (right == null) {
                System.err.println("Expected expression after " + operator);
                return null;
            }
            left = new BinaryOperationNode(left, right, operator);
        }
        return left;
    }

    private ExpressionNode parsePrimaryExpression() {
        if (pos >= tokens.size()) {
            return null;
        }
        Token token = tokens.get(pos);
        pos++;
        if (token.type == Token.TokenType.NUMBER) {
            boolean isInteger = !token.value.contains(".");
            return new NumberNode(token.value, isInteger);
        } else if (token.type == Token.TokenType.IDENTIFIER) {
            return new VariableNode(token.value);
        } else if (token.type == Token.TokenType.STRING) {
            return new StringNode(token.value);
        } else {
            System.err.println("Expected number, identifier, or string literal");
            return null;
        }
    }
}