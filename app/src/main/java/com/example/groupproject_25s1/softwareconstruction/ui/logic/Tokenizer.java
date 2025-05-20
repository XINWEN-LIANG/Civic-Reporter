//author@ Chaofan Huo u7845504
package com.example.groupproject_25s1.softwareconstruction.ui.logic;

import android.content.Context;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.Scanner;

public class Tokenizer {

    //We referred to the design thought and a few codes of the token, tokenizer and parser in lab06.
//But our content such as the Type, grammar, Word attributes, the rules in tokenizer,
// many methods and so on are very different, what we design for our own search function.

    private String buffer;
    private Token currentToken;

    private Context context;





    public Tokenizer(Context context,String text) {
        this.context = context;
        buffer = text;
        next();
    }


    public Tokenizer(String text) {
        buffer = text;
        next();
    }


    public void next() {
        buffer = buffer.stripLeading();

        if (buffer.isEmpty()) {
            currentToken = null;
            return;
        }

        // turn into lower word
        String[] listOfString = buffer.split("\\s+");
        String firstWord = listOfString[0];
        String lowerWord = firstWord.toLowerCase();


        try {
            if (lowerWord.equals("road") || lowerWord.equals("lamp") || lowerWord.equals("water") ||
                    lowerWord.equals("equipment") || lowerWord.equals("facilities") || lowerWord.equals("problem") ||
                    lowerWord.equals("points") || lowerWord.equals("telephone") || lowerWord.equals("booth") ||
                    lowerWord.equals("paths") || lowerWord.equals("space") || lowerWord.equals("drainage") ||
                    lowerWord.equals("system") || lowerWord.equals("elevator") || lowerWord.equals("sign") ||
                    lowerWord.equals("bus") || lowerWord.equals("station") || lowerWord.equals("fitness")
                    || lowerWord.equals("electricity")|| lowerWord.equals("light")|| lowerWord.equals("handrail")|| lowerWord.equals("toilet")
                    || lowerWord.equals("noise")|| lowerWord.equals("animal")|| lowerWord.equals("surveillance")|| lowerWord.equals("button")
                    || lowerWord.equals("pollution")|| lowerWord.equals("sidewalk")|| lowerWord.equals("wifi")) {
                currentToken = new Token(firstWord, Token.Type.NOUN);
            } else if (lowerWord.equals("submit") || lowerWord.equals("broken") || lowerWord.equals("damage") ||
                    lowerWord.equals("blocked") || lowerWord.equals("occupied") || lowerWord.equals("littering")
                    || lowerWord.equals("disable")|| lowerWord.equals("support")|| lowerWord.equals("failure")
                    || lowerWord.equals("waste")|| lowerWord.equals("cleaned") || lowerWord.equals("need")|| lowerWord.equals("pruning")) {
                currentToken = new Token(firstWord, Token.Type.VERB);
            } else if (lowerWord.equals("drinking") || lowerWord.equals("barrier-free") || lowerWord.equals("public") ||
                    lowerWord.equals("fire-fighting") || lowerWord.equals("pedestrian") || lowerWord.equals("green")
                    || lowerWord.equals("urban")|| lowerWord.equals("heating")|| lowerWord.equals("traffic")|| lowerWord.equals("not")
                    || lowerWord.equals("up")|| lowerWord.equals("emergency")) {
                currentToken = new Token(firstWord, Token.Type.ATTRIBUTE);
            } else {
                throw new Token.IllegalTokenException("token doesn't have type");
            }
        } catch (Token.IllegalTokenException problem) {
            Toast.makeText(context, "we don't have this type", Toast.LENGTH_SHORT).show();
        }


        if (currentToken != null) {
            int tokenLen = currentToken.getToken().length();
            buffer = buffer.substring(tokenLen).stripLeading(); // remove the token and following spaces
        }
    }



    public Token current() {
        return currentToken;
    }


    public boolean hasNext() {
        return currentToken != null;
    }





}
