package com.example.groupproject_25s1.softwareconstruction.ui.logic;

public class Attribute extends Word{

  public String attribute;

  public Word word;

  public Attribute(String attribute, Word word){
      this.attribute = attribute;
      this.word = word;
  }
    public Attribute(String attribute){
        this.attribute = attribute;
        this.word = null;
    }


    @Override
    public String getString() {
        return attribute;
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
