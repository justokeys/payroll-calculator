package com.pluralsight;

import java.util.Scanner;

public class PayRoll {
    public static void main(String[] args) {

        //Exercise 4
        Scanner theScanner = new Scanner(System.in);

        System.out.println("what is your name?");

        String name = theScanner.nextLine();

        System.out.println("How many hours have you worked?");

        double hourW = theScanner.nextDouble();

        System.out.println("What is your hourly rate?");

        double hourlyR = theScanner.nextDouble();
        double grossPay = hourlyR * hourW;


        //(Optional) if Statement overtime pay
        double overTimePay = (40 * hourlyR) + (hourW - 40) * (hourlyR * 1.5);

        if (hourW <= 40) {
            System.out.printf( "%s your Pay for the week is: $ %.2f", name, grossPay);
        } else {
            System.out.printf( "%s your Pay for the week is: $ %.2f", name, overTimePay);
        }













    }
}
