/*
 * Click nbfs://SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nibh://SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package genzcompiler;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Interpreter {
    private final Map<String, Object> variables = new HashMap<>();
    private final Map<String, Boolean> varTypes = new HashMap<>(); // true for int, false for double or string

    public void execute(List<ASTNode> nodes) {
        for (ASTNode node : nodes) {
            if (node instanceof AssignmentNode) {
                AssignmentNode assign = (AssignmentNode) node;
                Object value = evaluateExpression(assign.getValue());
                if (value != null) {
                    variables.put(assign.getVarName(), value);
                    varTypes.put(assign.getVarName(), assign.isInteger());
                }
            } else if (node instanceof SpillNode) {
                SpillNode spill = (SpillNode) node;
                Object value = evaluateExpression(spill.getExpression());
                if (value != null) {
                    System.out.println(value);
                }
            } else if (node instanceof VibeWithNode) {
                VibeWithNode vibe = (VibeWithNode) node;
                StringBuilder result = new StringBuilder();
                for (ExpressionNode operand : vibe.getOperands()) {
                    Object value = evaluateExpression(operand);
                    if (value != null) {
                        result.append(value.toString());
                    } else {
                        System.err.println("Invalid operand in vibeWith");
                        return;
                    }
                }
                System.out.println(result.toString());
            } else if (node instanceof SaylessNode) {
                System.out.print("\n");
            }
        }
    }

    private Object evaluateExpression(ExpressionNode node) {
        if (node instanceof NumberNode) {
            NumberNode numNode = (NumberNode) node;
            String value = numNode.getValue();
            try {
                if (numNode.isInteger()) {
                    return Integer.parseInt(value);
                } else {
                    return Double.parseDouble(value);
                }
            } catch (NumberFormatException e) {
                System.err.println("Invalid number format: " + value);
                return null;
            }
        } else if (node instanceof VariableNode) {
            VariableNode varNode = (VariableNode) node;
            String varName = varNode.getVarName();
            if (variables.containsKey(varName)) {
                return variables.get(varName);
            } else {
                System.err.println("Variable " + varName + " not defined");
                return null;
            }
        } else if (node instanceof StringNode) {
            return ((StringNode) node).getValue();
        } else if (node instanceof BinaryOperationNode) {
            BinaryOperationNode opNode = (BinaryOperationNode) node;
            Object left = evaluateExpression(opNode.getLeft());
            Object right = evaluateExpression(opNode.getRight());
            if (left == null || right == null) {
                return null;
            }

            // Type checking
            if (left instanceof String || right instanceof String) {
                System.err.println("Arithmetic operations not supported on strings");
                return null;
            }

            boolean isInteger = (left instanceof Integer) && (right instanceof Integer);
            double leftVal = left instanceof Integer ? (Integer) left : (Double) left;
            double rightVal = right instanceof Integer ? (Integer) right : (Double) right;

            switch (opNode.getOperator()) {
                case PLUS:
                    return isInteger ? (int) (leftVal + rightVal) : leftVal + rightVal;
                case MINUS:
                    return isInteger ? (int) (leftVal - rightVal) : leftVal - rightVal;
                case MULTIPLY:
                    return isInteger ? (int) (leftVal * rightVal) : leftVal * rightVal;
                case DIVIDE:
                    if (rightVal == 0) {
                        System.err.println("Division by zero");
                        return null;
                    }
                    return isInteger ? (int) (leftVal / rightVal) : leftVal / rightVal;
                default:
                    System.err.println("Unknown operator: " + opNode.getOperator());
                    return null;
            }
        }
        return null;
    }
}