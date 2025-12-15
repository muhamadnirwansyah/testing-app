package com.app.testing_app.logic;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class BilanganPrimaLogic {

    public static void main(String[] args){
        for (int i=1; i <= 100; i++){
            if (isPrima(i)){
                log.info("{} Bilangan Prima", i);
            }else{
                log.info("{}",i);
            }
        }
    }
    
    public static boolean isPrima(int input){
        if (input <= 1) return false;

        for (int i = 2; i <= Math.sqrt(input); i++){
            if (input % i == 0){
                return false;
            }
        }
        return true;
    }
}
