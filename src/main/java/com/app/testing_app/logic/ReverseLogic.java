package com.app.testing_app.logic;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ReverseLogic {

    public static void main(String[] args){
        String input="greate";
        reverseStr(input);
    }

    //logic reverse
    /** 1.	Input = “great”
            Output =”taerg”
            Buat algoritma input dan output di atas*/
    private static String reverseStr(String input){
        log.info("Input Process : {}",input);
        String output = new StringBuilder(input).reverse().toString();
        log.info("Data Original : {}", input);
        log.info("Data Reverse : {}", output);
        return output;
    }
}
