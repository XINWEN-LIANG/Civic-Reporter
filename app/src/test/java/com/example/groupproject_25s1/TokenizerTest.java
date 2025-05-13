package com.example.groupproject_25s1;


import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertFalse;


import com.example.groupproject_25s1.softwareconstruction.ui.logic.Token;
import com.example.groupproject_25s1.softwareconstruction.ui.logic.Tokenizer;

public class TokenizerTest {


    @Test//Test single valid verb token
    public void testSingleVerbToken() {
        Tokenizer test = new Tokenizer("Submit");
        assertEquals(new Token("Submit", Token.Type.VERB), test.current());
    }


    @Test//test the null situation
    public void testEmptyInputReturnsNullToken() {
        Tokenizer test = new Tokenizer("");
        assertNull(test.current());
    }

    @Test//Test advancing to second token after first
    public void testAdvanceToSecondToken() {
        Tokenizer test = new Tokenizer("Submit drinking");
        test.next();
        assertEquals(new Token("drinking", Token.Type.ATTRIBUTE), test.current());
    }


    @Test//test noun one word situation
    public void testSingleNounToken() {
        Tokenizer test = new Tokenizer("road");
        assertEquals(new Token("road", Token.Type.NOUN), test.current());
    }


    @Test//test attribute one word situation
    public void testSingleAttributeToken() {
        Tokenizer test = new Tokenizer("drinking");
        assertEquals(new Token("drinking", Token.Type.ATTRIBUTE), test.current());
    }


    @Test//Test multiple tokens with mixed types and final token check
    public void testMixedTokensSequence() {
        Tokenizer test = new Tokenizer("Submit road drinking problem");
        test.next();
        test.next();
        test.next();
        assertEquals(new Token("problem", Token.Type.NOUN), test.current());
    }

    @Test//Test tokenizer ends properly after consuming all tokens
    public void nextEndsProperly() {
        Tokenizer tokenizer = new Tokenizer("Submit road");
        tokenizer.next(); // “road”
        tokenizer.next(); // no token
        assertFalse(tokenizer.hasNext());
        assertNull(tokenizer.current());
    }

    @Test//Test multiple valid tokens processed in correct order
    public void testMultipleTokensInOrder() {
        Tokenizer tokenizer = new Tokenizer("Submit drinking road");

        assertEquals(new Token("Submit", Token.Type.VERB), tokenizer.current());

        tokenizer.next();
        assertEquals(new Token("drinking", Token.Type.ATTRIBUTE), tokenizer.current());

        tokenizer.next();
        assertEquals(new Token("road", Token.Type.NOUN), tokenizer.current());

        tokenizer.next();
        assertNull(tokenizer.current());
        assertFalse(tokenizer.hasNext());
    }

    @Test(timeout = 1000)//test error situation
    public void illegalTokenHandledGracefully() {
        assertThrows(Token.IllegalTokenException.class, () -> {
            Tokenizer test = new Tokenizer("Submit error");
            test.next();
        });
    }

    @Test//Throw exception when the first token is illegal
    public void testThrowsOnIllegalFirstToken() {
        assertThrows(Token.IllegalTokenException.class, () -> {
            new Tokenizer("illegal");// invalid word
        });
    }

    @Test//Throw exception when the first token is illegal2
    public void testCompletelyIllegalInput() {
        assertThrows(Token.IllegalTokenException.class, () -> {
            new Tokenizer("asdfgh");// invalid word
        });
    }


    @Test//Handle multiple leading/trailing/middle spaces correctly
    public void testInputWithExtraSpaces() {
        Tokenizer tokenizer = new Tokenizer("   Submit   road  ");
        assertEquals(new Token("Submit", Token.Type.VERB), tokenizer.current());
        tokenizer.next();
        assertEquals(new Token("road", Token.Type.NOUN), tokenizer.current());
        tokenizer.next();
        assertFalse(tokenizer.hasNext());
    }


    @Test//Case-insensitive match (e.g., "submit" should match "Submit")
    public void testTokenCaseInsensitiveMatch() {
        Tokenizer tokenizer = new Tokenizer("sUbMiT");
        assertEquals(new Token("sUbMiT", Token.Type.VERB), tokenizer.current());
    }


    @Test//Illegal token appears, tokenizer should throw at that point
    public void testThrowsOnIllegalTokenInMiddle() {
        assertThrows(Token.IllegalTokenException.class, () -> {
            Tokenizer tokenizer = new Tokenizer("Submit unknown road");
            tokenizer.next(); // first: Submit
            assertEquals(new Token("Submit", Token.Type.VERB), tokenizer.current());
            tokenizer.next(); // second: "unknown" → will throw
        });
    }

    @Test//Illegal token appears at the end of the input
    public void testThrowsOnIllegalTokenAtEnd() {
        assertThrows(Token.IllegalTokenException.class, () -> {
            Tokenizer tokenizer = new Tokenizer("Submit road error"); // "error" is illegal
            tokenizer.next(); // Submit
            tokenizer.next(); // road
            tokenizer.next(); // error → should throw
        });
    }

    @Test//Input starts with two consecutive illegal tokens
    public void testMultipleIllegalTokens() {
        assertThrows(Token.IllegalTokenException.class, () -> {
            Tokenizer tokenizer = new Tokenizer("unknown1 unknown2 Submit");
            tokenizer.next(); // unknown1 → should immediately throw
        });
    }


    @Test//Repeated valid tokens are handled correctly in sequence
    public void testRepeatedTokens() {
        Tokenizer tokenizer = new Tokenizer("road road");
        assertEquals(new Token("road", Token.Type.NOUN), tokenizer.current());
        tokenizer.next();
        assertEquals(new Token("road", Token.Type.NOUN), tokenizer.current());
    }

    @Test//Legal token followed by multiple spaces and then an illegal token
    public void testLegalThenSpacesThenIllegal() {
        assertThrows(Token.IllegalTokenException.class, () -> {
            Tokenizer tokenizer = new Tokenizer("Submit       unknown");
            tokenizer.next(); // Submit
            tokenizer.next(); // unknown → should throw
        });
    }

}
