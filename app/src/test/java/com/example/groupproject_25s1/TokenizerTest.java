package com.example.groupproject_25s1;


import org.junit.Test;
import org.junit.Assert.*;
import static org.junit.Assert.assertEquals;

import com.example.groupproject_25s1.softwareconstruction.ui.logic.Token;
import com.example.groupproject_25s1.softwareconstruction.ui.logic.Tokenizer;

public class TokenizerTest {


    @Test
    public void nextCorrect() {
        Tokenizer test1 = new Tokenizer("Submit");
        assertEquals(new Token("Submit", Token.Type.VERB), test1.current());
    }
}
