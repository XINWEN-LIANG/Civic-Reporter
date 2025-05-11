package com.example.groupproject_25s1;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import com.example.groupproject_25s1.softwareconstruction.ui.logic.Attribute;
import com.example.groupproject_25s1.softwareconstruction.ui.logic.Noun;
import com.example.groupproject_25s1.softwareconstruction.ui.logic.Parser;
import com.example.groupproject_25s1.softwareconstruction.ui.logic.Token;
import com.example.groupproject_25s1.softwareconstruction.ui.logic.Tokenizer;
import com.example.groupproject_25s1.softwareconstruction.ui.logic.Verb;
import com.example.groupproject_25s1.softwareconstruction.ui.logic.Word;


public class ParserTest {


    @Test//Test returns null when given a token of the wrong type
    public void testParseNounReturnsNullOnError() {
        Tokenizer tokenizer = new Tokenizer("submit"); // verb
        Parser parser = new Parser(tokenizer);
        Word result = parser.parseNoun(); // noun
        assertNull(result); // return null
    }

    @Test//test parsing a single valid verb token
    public void testParseSingleVerb() {
        Tokenizer tokenizer = new Tokenizer("Submit");
        Parser parser = new Parser(tokenizer);
        assertEquals(new Verb("Submit"), parser.parseWord());
    }

    @Test//test parsing a single attribute token
    public void testParseSingleAttribute() {
        Tokenizer tokenizer = new Tokenizer("drinking");
        Parser parser = new Parser(tokenizer);
        assertEquals(new Attribute("drinking"), parser.parseWord());
    }

    @Test//test parsing a single noun token
    public void testParseSingleNoun() {
        Tokenizer tokenizer = new Tokenizer("road");
        Parser parser = new Parser(tokenizer);
        assertEquals(new Noun("road"), parser.parseWord());
    }

    @Test//test parseVerb with chained verbs
    public void testParseChainedVerbs() {
        Tokenizer tokenizer = new Tokenizer("Submit blocked");
        Parser parser = new Parser(tokenizer);
        assertEquals(new Verb("Submit", new Verb("blocked")), parser.parseVerb());
    }


    @Test//test parseAttribute with chained attributes
    public void testParseChainedAttributes() {
        Tokenizer tokenizer = new Tokenizer("public pedestrian");
        Parser parser = new Parser(tokenizer);
        assertEquals(new Attribute("public", new Attribute("pedestrian")), parser.parseAttribute());
    }


    @Test//test parseNoun with two chained nouns
    public void testParseChainedNouns() {
        Tokenizer tokenizer = new Tokenizer("road lamp");
        Parser parser = new Parser(tokenizer);
        assertEquals(new Noun("road",new Noun("lamp")), parser.parseNoun());
    }

    @Test//test parsing a verb followed by a noun (e.g., "Submit road")
    public void testParseVerbFollowedByNoun() {
        Tokenizer tokenizer = new Tokenizer("Submit road");
        Parser parser = new Parser(tokenizer);
        assertEquals(new Verb("Submit", new Noun("road")), parser.parseWord());
    }

    @Test//Test an attribute followed by a verb (green submit)
    public void testAttributeFollowedByVerb() {
        Tokenizer tokenizer = new Tokenizer("green submit");
        Parser parser = new Parser(tokenizer);
        assertEquals(new Attribute("green", new Verb("submit")), parser.parseAttribute());
    }

    @Test//Test nested structure: submit → green → lamp.
    public void testParseVerbWithAttributeAndNoun() {
        Tokenizer tokenizer = new Tokenizer("submit green lamp");
        Parser parser = new Parser(tokenizer);
        assertEquals(new Verb("submit", new Attribute("green", new Noun("lamp"))), parser.parseVerb());
    }


    @Test//test many words and many types
    public void testParseDeepNestedStructure() {
        Tokenizer tokenizer = new Tokenizer("Submit drinking road drinking");
        Parser parser = new Parser(tokenizer);
        assertEquals(new Verb("Submit", new Attribute("drinking", new Noun("road", new Attribute("drinking")))), parser.parseWord());
    }


    @Test //test case-insensitive token parsing (e.g., "SubMit Road")
    public void testParseCaseInsensitiveTokens() {
        Tokenizer tokenizer = new Tokenizer("SubMit Road");
        Parser parser = new Parser(tokenizer);
        assertEquals(new Verb("SubMit", new Noun("Road")), parser.parseWord());
    }


    @Test//test error situation
    (expected = Token.IllegalTokenException.class)
    public void parseNounCorrect3() {
        Tokenizer tokenizer = new Tokenizer("error");
        Parser parser = new Parser(tokenizer);
        parser.parseNoun();
    }

    @Test//test error situation(unknown token)
    (expected = Token.IllegalTokenException.class)
    public void testParseWordWithUnknownToken() {
        Tokenizer tokenizer = new Tokenizer("Submit error");
        Parser parser = new Parser(tokenizer);
        parser.parseWord();
    }

    //Test when a verb token is incorrectly handled as a noun
    @Test(expected = Parser.IllegalProductionException.class)
    public void testParseNounWithVerbToken() {
        Tokenizer tokenizer = new Tokenizer("submit");
        Parser parser = new Parser(tokenizer);
        parser.parseNoun(); // submit 是 VERB，不是 NOUN → 抛出 Parser.IllegalProductionException
    }

    //Test a valid sequence followed by an illegal token (e.g., road lamp unknown)
    @Test(expected = Token.IllegalTokenException.class)
    public void testExtraUnknownTokenAtEnd() {
        Tokenizer tokenizer = new Tokenizer("road lamp unknown"); // illegal
        Parser parser = new Parser(tokenizer);
        parser.parseWord();
    }

    //Test input consisting only of whitespace
    @Test
// Test input with only whitespace, which should lead to parseWord() returning null (no token parsed)
    public void testEmptyStringWithWhitespace() {
        Tokenizer tokenizer = new Tokenizer("    ");
        Parser parser = new Parser(tokenizer);
        assertNull(parser.parseWord()); // return null
    }



    @Test//Test input with multiple spaces between valid tokens
    public void testMultipleSpacesBetweenWords() {
        Tokenizer tokenizer = new Tokenizer("submit    road   lamp");
        Parser parser = new Parser(tokenizer);
        assertEquals(new Verb("submit", new Noun("road", new Noun("lamp"))), parser.parseWord());
    }



}
