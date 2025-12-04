/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.test;

import java.util.stream.IntStream;

/**
 *
 * @author slend
 */

public class FizzBuzz {

    public static void printFizzBuzz(int start, int end, 
                                     int multiple1, String term1, 
                                     int multiple2, String term2) {
        
        System.out.println("--- FizzBuzz de " + start + " a " + end + " ---");
        
        IntStream.rangeClosed(start, end)
                 .mapToObj(i -> {
                     String result = "";
                     
                     if (i % multiple1 == 0) {
                         result += term1;
                     }
                     if (i % multiple2 == 0) {
                         result += term2;
                     }
                     
                     return result.isEmpty() ? String.valueOf(i) : result;
                 })
                 .forEach(System.out::println);
        
        System.out.println("---------------------------------");
    }

    public static void main(String[] args) {
        
        System.out.println("Ejemplo 1 (1-100, 3:Fizz, 5:Buzz)");
        printFizzBuzz(1, 100, 3, "Fizz", 5, "Buzz");

        System.out.println("\nEjemplo 2 (10-20, 2:Bim, 7:Bam)");
        printFizzBuzz(10, 20, 2, "Bim", 7, "Bam");
    }
}