//author@ Chaofan Huo u7845504
package com.example.groupproject_25s1.softwareconstruction.ui.logic;

import android.content.Intent;
import android.widget.Toast;

import com.example.groupproject_25s1.softwareconstruction.ui.fragments.ReportFragment;

import java.util.Map;

public class Parser {

    //We referred to the design thought and a few codes of the token, tokenizer and parser in lab06.
//But our content such as the Type, grammar, Word attributes, the rules in tokenizer,
// many methods and so on are very different, what we design for our own search function.

    public static class IllegalProductionException extends IllegalArgumentException {
        public IllegalProductionException(String errorMessage) {
            super(errorMessage);
        }
    }

    // The tokenizer (class field) this parser will use.
    Tokenizer tokenizer;

    public Parser(Tokenizer tokenizer) {
        this.tokenizer = tokenizer;
    }


//  There are the grammar rule:
     //<word> ::= <verb> | <attribute> | <noun>
     //<verb> ::= submit | broken | damage | blocked | occupied | failure | littering | disable | support | waste | cleaned | need | pruning | <word>
     // <attribute> ::= drinking | barrier-free | public | fire-fighting | pedestrian | green | urban | heating | traffic | not | up | emergency | <word>
     //<noun> ::= lamp | road | water | equipment | facilities | problem | points | telephone | booth | paths | space | drainage | system | elevator | sign | bus | station | fitness | electricity | light | handrail | toilet | noise | animal | surveillance | button | pollution | sidewalk | wifi


    public Word parseWord(){
       Word verb = parseVerb();
       return verb;
    }


    public Word parseVerb(){
        Word attribute = parseAttribute();
        Token token = tokenizer.current();

        if (token != null) {
            if (token.getType() == Token.Type.VERB) {
                String use = token.getToken();
                tokenizer.next();
                if (tokenizer.current() == null) {
                    return new Verb(use);
                } else {
                    return new Verb(use, parseWord());
                }
            } else {
                return attribute;
            }
        }else {
            return attribute;
        }

    }




    public  Word parseAttribute(){
        Word noun = parseNoun();
        Token token = tokenizer.current();
       if (token != null) {
           if (token.getType() == Token.Type.ATTRIBUTE) {
               String use = token.getToken();
               tokenizer.next();
               if (tokenizer.current() == null) {
                   return new Attribute(use);
               } else {
                   return new Attribute(use, parseWord());
               }
           } else {
               return noun;
           }
       }

       else {
           return noun;
       }

    }



    public  Word parseNoun(){
           Token token = tokenizer.current();
    try {
        if (token != null) {
            if (token.getType() == Token.Type.NOUN) {
                String use = token.getToken();
                tokenizer.next();
                if (tokenizer.current() == null) {
                    return new Noun(use);
                } else {
                    return new Noun(use, parseWord());
                }
            } else {
                throw new IllegalProductionException("Unexpected token: " + token.getToken());
            }
        }
        else {
            throw new IllegalProductionException("Unexpected token: " + "nothing");
        }
    }catch (Parser.IllegalProductionException problem){
        return null;
       }
    }






}
