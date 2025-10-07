/*
 * Click nbfs://SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package genzcompiler;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String> lines = new ArrayList<>();

        // Read input file from hardcoded path
        try (BufferedReader reader = new BufferedReader(new FileReader("src_codes\\sample.gz.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                lines.add(line);
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
            System.exit(1);
        }

        // Combine lines into a single string for lexing
        String code = String.join("\n", lines);

        // Tokenize the input
        Lexer lexer = new Lexer(code);
        List<Token> tokens = lexer.tokenize();

        // Parse into AST
        Parser parser = new Parser(tokens);
        List<ASTNode> ast = parser.parse();

        // Execute the AST
        Interpreter interpreter = new Interpreter();
        interpreter.execute(ast);
    }
}