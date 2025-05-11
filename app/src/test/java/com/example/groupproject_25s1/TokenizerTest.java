package com.example.groupproject_25s1;


import org.junit.Test;
import org.junit.Assert.*;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import com.example.groupproject_25s1.softwareconstruction.ui.logic.Token;
import com.example.groupproject_25s1.softwareconstruction.ui.logic.Tokenizer;

public class TokenizerTest {


    @Test//test one word situation
    public void nextCorrect() {
        Tokenizer test = new Tokenizer("Submit");
        assertEquals(new Token("Submit", Token.Type.VERB), test.current());
    }


    @Test//test the null situation
    public void nextCorrect2() {
        Tokenizer test = new Tokenizer("");
        assertNull(test.current());
    }

    @Test//test two word situation with space
    public void nextCorrect3() {
        Tokenizer test = new Tokenizer("Submit drinking");
        test.next();
        assertEquals(new Token("drinking", Token.Type.ATTRIBUTE), test.current());
    }


    @Test//test noun one word situation
    public void nextCorrect4() {
        Tokenizer test = new Tokenizer("road");
        assertEquals(new Token("road", Token.Type.NOUN), test.current());
    }


    @Test//test attribute one word situation
    public void nextCorrect5() {
        Tokenizer test = new Tokenizer("drinking");
        assertEquals(new Token("drinking", Token.Type.ATTRIBUTE), test.current());
    }


    @Test//test different kinds of the types compose and many words compose.
    public void nextCorrect6() {
        Tokenizer test = new Tokenizer("Submit road drinking problem");
        test.next();
        test.next();
        test.next();
        assertEquals(new Token("problem", Token.Type.NOUN), test.current());
    }


    @Test//test error situation
    (expected = Token.IllegalTokenException.class)
    public void nextCorrect7() {
        Tokenizer test = new Tokenizer("Submit error");
        test.next();
    }







}
