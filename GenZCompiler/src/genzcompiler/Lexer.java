package genzcompiler;
import java.util.ArrayList;
import java.util.List;

public class Lexer {
    private final String input;
    private int pos = 0;

    public Lexer(String input) {
        this.input = input;
    }

    public List<Token> tokenize() {
        List<Token> tokens = new ArrayList<>();
        while (pos < input.length()) {
            char current = input.charAt(pos);

            // Skip whitespace
            if (Character.isWhitespace(current)) {
                pos++;
                continue;
            }

            // Handle comments (chat: ...)
            if (current == 'c' && input.startsWith("chat:", pos)) {
                pos += 5; // Skip "chat:"
                while (pos < input.length() && input.charAt(pos) != '\n') {
                    pos++; // Skip until end of line
                }
                continue;
            }

            // Handle 'tea' keyword
            if (current == 't' && input.startsWith("tea", pos)) {
                tokens.add(new Token(Token.TokenType.TEA, "tea"));
                pos += 3;
                continue;
            }

            // Handle 'spill' keyword
            if (current == 's' && input.startsWith("spill", pos)) {
                tokens.add(new Token(Token.TokenType.SPILL, "spill"));
                pos += 5;
                continue;
            }

            // Handle 'sayless' keyword
            if (current == 's' && input.startsWith("sayless", pos)) {
                tokens.add(new Token(Token.TokenType.SAYLESS, "sayless"));
                pos += 7;
                continue;
            }

            // Handle 'vibeWith' keyword
            if (current == 'v' && input.startsWith("vibeWith", pos)) {
                tokens.add(new Token(Token.TokenType.VIBEWITH, "vibeWith"));
                pos += 8;
                continue;
            }

            // Handle 'noDeci' keyword
            if (current == 'n' && input.startsWith("noDeci", pos)) {
                tokens.add(new Token(Token.TokenType.NODECI, "noDeci"));
                pos += 6;
                continue;
            }

            // Handle 'yesDeci' keyword
            if (current == 'y' && input.startsWith("yesDeci", pos)) {
                tokens.add(new Token(Token.TokenType.YESDECI, "yesDeci"));
                pos += 7;
                continue;
            }

            // Handle identifiers (variable names)
            if (Character.isLetter(current)) {
                StringBuilder identifier = new StringBuilder();
                while (pos < input.length() && (Character.isLetterOrDigit(input.charAt(pos)) || input.charAt(pos) == '_')) {
                    identifier.append(input.charAt(pos));
                    pos++;
                }
                String id = identifier.toString();
                if (id.equals("tea") || id.equals("spill") || id.equals("vibeWith") || id.equals("noDeci") || id.equals("yesDeci") || id.equals("sayless")) {
                    System.err.println("Error: '" + id + "' is a reserved keyword");
                    pos++;
                    continue;
                }
                tokens.add(new Token(Token.TokenType.IDENTIFIER, id));
                continue;
            }

            // Handle string literals (e.g., "hello world")
            if (current == '"') {
                StringBuilder value = new StringBuilder();
                pos++; // Skip opening quote
                while (pos < input.length() && input.charAt(pos) != '"') {
                    if (input.charAt(pos) == '\\' && pos + 7 < input.length() && input.startsWith("\\sayless", pos)) {
                        value.append('\n');
                        pos += 8; // Skip "\sayless"
                    } else if (input.charAt(pos) == '\\') {
                        pos++; // Skip backslash
                        if (pos < input.length()) {
                            value.append('\\').append(input.charAt(pos));
                            pos++;
                        }
                    } else {
                        value.append(input.charAt(pos));
                        pos++;
                    }
                }
                if (pos < input.length()) {
                    pos++; // Skip closing quote
                }
                tokens.add(new Token(Token.TokenType.STRING, value.toString()));
                continue;
            }

            // Handle numeric literals (integers and floats)
            if (Character.isDigit(current) || current == '.') {
                StringBuilder number = new StringBuilder();
                boolean hasDecimal = false;
                while (pos < input.length() && (Character.isDigit(input.charAt(pos)) || input.charAt(pos) == '.')) {
                    if (input.charAt(pos) == '.') {
                        if (hasDecimal) {
                            System.err.println("Invalid number: multiple decimal points");
                            break;
                        }
                        hasDecimal = true;
                    }
                    number.append(input.charAt(pos));
                    pos++;
                }
                tokens.add(new Token(Token.TokenType.NUMBER, number.toString()));
                continue;
            }

            // Handle operators and punctuation
            if (current == '=') {
                tokens.add(new Token(Token.TokenType.EQUALS, "="));
                pos++;
                continue;
            }
            if (current == ';') {
                tokens.add(new Token(Token.TokenType.SEMICOLON, ";"));
                pos++;
                continue;
            }
            if (current == '+') {
                tokens.add(new Token(Token.TokenType.PLUS, "+"));
                pos++;
                continue;
            }
            if (current == '-') {
                tokens.add(new Token(Token.TokenType.MINUS, "-"));
                pos++;
                continue;
            }
            if (current == '*') {
                tokens.add(new Token(Token.TokenType.MULTIPLY, "*"));
                pos++;
                continue;
            }
            if (current == '/') {
                tokens.add(new Token(Token.TokenType.DIVIDE, "/"));
                pos++;
                continue;
            }

            // Handle unexpected characters
            System.err.println("Unexpected character: " + current);
            pos++;
        }
        return tokens;
    }
}