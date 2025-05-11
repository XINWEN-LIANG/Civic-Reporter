package com.example.groupproject_25s1.softwareconstruction.ui.logic;

import android.content.Context;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.Scanner;

public class Tokenizer {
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

        if (buffer.isEmpty()) {
            currentToken = null;
            return;
        }



        String[] listOfString = buffer.split(" ");
        String firstWord = listOfString[0];



      try {
          if (firstWord.equals("road")||firstWord.equals("lamp")||firstWord.equals("water")||firstWord.equals("equipment")
                  ||firstWord.equals("facilities")||firstWord.equals("problem")||firstWord.equals("points")||firstWord.equals("telephone")
                  ||firstWord.equals("booth")||firstWord.equals("paths")||firstWord.equals("space")||firstWord.equals("drainage")
                  ||firstWord.equals("system")||firstWord.equals("elevator")
                  ||firstWord.equals("sign")||firstWord.equals("bus")||firstWord.equals("station")||firstWord.equals("fitness"))
              currentToken = new Token(firstWord, Token.Type.NOUN);


          else if (firstWord.equals("Submit")||firstWord.equals("broken")||firstWord.equals("damage")
                  ||firstWord.equals("blocked")||firstWord.equals("occupied")|| firstWord.equals("failure"))
              currentToken = new Token(firstWord, Token.Type.VERB);

          else if (firstWord.equals("drinking")||firstWord.equals("barrier-free")||firstWord.equals("public")
                  ||firstWord.equals("fire-fighting")||firstWord.equals("pedestrian")|| firstWord.equals("green"))
              currentToken = new Token(firstWord, Token.Type.ATTRIBUTE);
          else {
              throw new Token.IllegalTokenException("token doesn't have type");
          }
      }catch (Token.IllegalTokenException problem) {
          Toast.makeText(context, "we don't have this type", Toast.LENGTH_SHORT).show();
      }



       if (currentToken != null) {
           int tokenLen = currentToken.getToken().length();
           if (buffer.contains(" ")) {
               buffer = buffer.substring(tokenLen + 1);
           } else {
               buffer = buffer.substring(tokenLen);
           }
       }




    }







    public Token current() {
        return currentToken;
    }


    public boolean hasNext() {
        return currentToken != null;
    }





}
