/*
 * Click nbfs://SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package genzcompiler;

public class Token {
    public enum TokenType {
        TEA, SPILL, SAYLESS, VIBEWITH, NODECI, YESDECI, IDENTIFIER, STRING, NUMBER, EQUALS, SEMICOLON, 
        PLUS, MINUS, MULTIPLY, DIVIDE
    }

    public final TokenType type;
    public final String value;

    public Token(TokenType type, String value) {
        this.type = type;
        this.value = value;
    }

    @Override
    public String toString() {
        return "Token{" + type + ", " + value + "}";
    }
}