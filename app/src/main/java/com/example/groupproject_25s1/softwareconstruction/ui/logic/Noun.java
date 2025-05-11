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



}
