package com.pluralsight;

import java.util.Scanner;

public class PayRoll {
    public static void main(String[] args) {

        //Exercise 4

      String userN = userName();

      userPay(userN);


    }

    public static String userName(){

        Scanner theScanner = new Scanner(System.in);

        System.out.println("what is your name?");

        String name = theScanner.nextLine();

        System.out.println(name);


        return name;
    }

    public static double userPay(String theNameWeNeed) {
        Scanner theScanner = new Scanner(System.in);


        System.out.println("How many hours have you worked?");

        double hourW = theScanner.nextDouble();

        System.out.println("What is your hourly rate?");

        double hourlyR = theScanner.nextDouble();

        double grossPay = hourlyR * hourW;


        double overTimePay = (40 * hourlyR) + (hourW - 40) * (hourlyR * 1.5);

        if (hourW <= 40) {
            System.out.printf(userName(), "%s your Pay for the week is: $ %.2f",theNameWeNeed, grossPay);
            return grossPay;
        } else {
            System.out.printf(  "%s your Pay for the week is: $ %.2f", theNameWeNeed, overTimePay);
            return overTimePay;
        }


    }





}
