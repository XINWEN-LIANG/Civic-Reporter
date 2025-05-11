package com.example.groupproject_25s1;

import org.junit.Test;
import org.junit.Assert.*;
import static org.junit.Assert.assertEquals;

import com.example.groupproject_25s1.softwareconstruction.ui.logic.Attribute;
import com.example.groupproject_25s1.softwareconstruction.ui.logic.Noun;
import com.example.groupproject_25s1.softwareconstruction.ui.logic.Parser;
import com.example.groupproject_25s1.softwareconstruction.ui.logic.Token;
import com.example.groupproject_25s1.softwareconstruction.ui.logic.Tokenizer;
import com.example.groupproject_25s1.softwareconstruction.ui.logic.Verb;


public class ParserTest {






    @Test//test one word and one type
    public void parseWordCorrect1() {
        Tokenizer tokenizer = new Tokenizer("Submit");
        Parser parser = new Parser(tokenizer);
        assertEquals(new Verb("Submit"), parser.parseWord());
    }

    @Test//test two word and two types
    public void parseWordCorrect2() {
        Tokenizer tokenizer = new Tokenizer("Submit road");
        Parser parser = new Parser(tokenizer);
        assertEquals(new Verb("Submit", new Noun("road")), parser.parseWord());
    }
    @Test//test one word and Attribute type
    public void parseWordCorrect3() {
        Tokenizer tokenizer = new Tokenizer("drinking");
        Parser parser = new Parser(tokenizer);
        assertEquals(new Attribute("drinking"), parser.parseWord());
    }
    @Test//test one word and Noun type
    public void parseWordCorrect4() {
        Tokenizer tokenizer = new Tokenizer("road");
        Parser parser = new Parser(tokenizer);
        assertEquals(new Noun("road"), parser.parseWord());
    }
    @Test//test many words and many types
    public void parseWordCorrect5() {
        Tokenizer tokenizer = new Tokenizer("Submit drinking road drinking");
        Parser parser = new Parser(tokenizer);
        assertEquals(new Verb("Submit", new Attribute("drinking", new Noun("road", new Attribute("drinking")))), parser.parseWord());
    }

    @Test//test error situation
    (expected = Parser.IllegalProductionException.class)
    public void parseWordCorrect6() {
        Tokenizer tokenizer = new Tokenizer("Submit error");
        Parser parser = new Parser(tokenizer);
        parser.parseWord();
    }




    @Test
    public void parseVerbCorrect() {
        Tokenizer tokenizer = new Tokenizer("Submit");
        Parser parser = new Parser(tokenizer);
        assertEquals(new Verb("Submit"), parser.parseVerb());
    }

    @Test
    public void parseVerbCorrect2() {
        Tokenizer tokenizer = new Tokenizer("Submit blocked");
        Parser parser = new Parser(tokenizer);
        assertEquals(new Verb("Submit", new Verb("blocked")), parser.parseVerb());
    }

    @Test//test error situation
    (expected = Parser.IllegalProductionException.class)
    public void parseVerbCorrect3() {
        Tokenizer tokenizer = new Tokenizer("Submit error");
        Parser parser = new Parser(tokenizer);
        parser.parseVerb();
    }


    @Test
    public void parseAttributeCorrect() {
        Tokenizer tokenizer = new Tokenizer("pedestrian");
        Parser parser = new Parser(tokenizer);
        assertEquals(new Attribute("pedestrian"), parser.parseAttribute());
    }

    @Test
    public void parseAttributeCorrect2() {
        Tokenizer tokenizer = new Tokenizer("public pedestrian");
        Parser parser = new Parser(tokenizer);
        assertEquals(new Attribute("public", new Attribute("pedestrian")), parser.parseAttribute());
    }

    @Test//test error situation
    (expected = Parser.IllegalProductionException.class)
    public void parseAttributeCorrect3() {
        Tokenizer tokenizer = new Tokenizer("error");
        Parser parser = new Parser(tokenizer);
        parser.parseAttribute();
    }



    @Test
    public void parseNounCorrect() {
        Tokenizer tokenizer = new Tokenizer("road");
        Parser parser = new Parser(tokenizer);
        assertEquals(new Noun("road"), parser.parseNoun());
    }

    @Test
    public void parseNounCorrect2() {
        Tokenizer tokenizer = new Tokenizer("road lamp");
        Parser parser = new Parser(tokenizer);
        assertEquals(new Noun("road",new Noun("lamp")), parser.parseNoun());
    }

    @Test//test error situation
    (expected = Parser.IllegalProductionException.class)
    public void parseNounCorrect3() {
        Tokenizer tokenizer = new Tokenizer("error");
        Parser parser = new Parser(tokenizer);
        parser.parseNoun();
    }





}
