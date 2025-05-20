//author@ Chaofan Huo u7845504
package com.example.groupproject_25s1.softwareconstruction.ui.logic;

import java.util.Objects;

public class Token {

    //We referred to the design thought and a few codes of the token, tokenizer and parser in lab06.
//But our content such as the Type, grammar, Word attributes, the rules in tokenizer,
// many methods and so on are very different, what we design for our own search function.

    public static Exception IllegalTokenException;

    public enum Type {VERB, ATTRIBUTE, NOUN}


    public static class IllegalTokenException extends IllegalArgumentException {
        public IllegalTokenException(String errorMessage) {
            super(errorMessage);
        }
    }


    private final String token;
    private final Type type;



    public Token(String token, Type type) {
        this.token = token;
        this.type = type;
    }

    public String getToken() {
        return token;
    }

    public Type getType() {
        return type;
    }



    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof Token)) return false;
        return this.type == ((Token) other).getType() && this.token.equals(((Token) other).getToken());
    }

    @Override
    public int hashCode() {
        return Objects.hash(token, type);
    }





}
