//author@ Chaofan Huo u7845504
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

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof Attribute)) return false;
        if (this.getWord() == null){
            return this.attribute.equals(((Attribute) other).getString());
        }else {
            return this.attribute.equals(((Attribute) other).getString()) && this.word.equals(((Attribute) other).getWord());
        }
    }



}
