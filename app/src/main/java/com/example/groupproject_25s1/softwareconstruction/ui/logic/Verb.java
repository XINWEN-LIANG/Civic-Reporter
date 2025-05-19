//author@ Chaofan Huo u7845504
package com.example.groupproject_25s1.softwareconstruction.ui.logic;

public class Verb extends Word{

    public String verb;
    public Word word;
    public Verb(String verb, Word word){
        this.verb = verb;
        this.word = word;
    }

    public Verb(String verb){
        this.verb = verb;
        this.word = null;
    }

    @Override
    public String getString() {
        return verb;
    }

    @Override
    public Word getWord() {
        return word;
    }

    @Override
    public int evaluate() {
        if (word == null){
            return  1;
        }else {
        return 1 + word.evaluate();
        }
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof Verb)) return false;
        if (this.getWord() == null){
            return this.verb.equals(((Verb) other).getString());
        }else {
            return this.verb.equals(((Verb) other).getString()) && this.word.equals(((Verb) other).getWord());
        }
    }



}
