//author@ Chaofan Huo u7845504
package com.example.groupproject_25s1.softwareconstruction.ui.logic;

public class Noun extends Word {
    public String noun;

    public Word word;

    public Noun(String noun){
        this.noun = noun;
        this.word = null;
    }
    public Noun(String noun, Word word){
        this.noun = noun;
        this.word = word;
    }


    @Override
    public String getString() {
        return noun;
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
        if (!(other instanceof Noun)) return false;
        if (this.getWord() == null){
            return this.noun.equals(((Noun) other).getString());
        }else {
            return this.noun.equals(((Noun) other).getString()) && this.word.equals(((Noun) other).getWord());
        }
    }



}
