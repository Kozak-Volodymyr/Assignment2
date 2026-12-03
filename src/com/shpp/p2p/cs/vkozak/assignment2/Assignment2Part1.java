package com.shpp.p2p.cs.vkozak.assignment2;

import java.util.Scanner;

/**
 * Task 1:create console program founding roots of quadratic equation
 **/
public class Assignment2Part1 {
    public static void main(String[] args) {

        /* initiate scanner to read values entered by users */
        Scanner sc = new Scanner(System.in);
        double a = readNumbers("Please enter your a: ", sc);
        double b = readNumbers("Please enter your b: ", sc);
        double c = readNumbers("Please enter your c: ", sc);
        findRoots(a, b, c);
    }

    /**
     * Method used to print out text and read value entered by user
     **/
    private static Double readNumbers(String text, Scanner sc) {
        System.out.print(text);
        return sc.nextDouble();
    }


    /**
     * Method which finds discriminant and use it to find roots of equation
     **/
    private static void findRoots(double a, double b, double c) {
        double discriminant = Math.pow(b, 2) - 4 * a * c;
        if (discriminant > 0) {
            double x1 = (-b + Math.sqrt(discriminant)) / (2 * a);
            double x2 = (-b - Math.sqrt(discriminant)) / (2 * a);
            System.out.println("There are two roots: " + x1 + " and " + x2);
        } else if (discriminant == 0) {
            double x = -b / (2 * a);
            System.out.println("There is one root: " + x);
        } else {
            System.out.println("There are no real roots");
        }
    }


}
