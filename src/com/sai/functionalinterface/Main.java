package com.sai.functionalinterface;

public class Main {
    public static void main(String[] args){
        FunctionalInterface fi = (a,b) -> a+b;
        System.out.println("sum:" + fi.sum(15,20));


        FunctionalInterfacePrintFiveNumbers fiveNumbers = () -> {
            for (int i=1; i<=5; i++){
                System.out.println(i);
            }
        };
        fiveNumbers.printFiveNumbers();
    }
}
