package com.shpp.p2p.cs.vkozak.assignment2;

import com.shpp.cs.a.console.TextProgram;

/**
 * Task 1:create console program founding roots of quadratic equation
 **/
public class Assignment2Part1 extends TextProgram {

    /**
     * Text for input of user for variable a of square equation
     */
    private static final String TEXT_FOR_VARIABLE_A = "Please enter a: ";

    /**
     * Text for input of user for variable b of square equation
     */
    private static final String TEXT_FOR_VARIABLE_B = "Please enter b: ";

    /**
     * Text for input of user for variable c of square equation
     */
    private static final String TEXT_FOR_VARIABLE_C = "Please enter c: ";

    /**
     * Static variable used to find discriminant
     */
    private static final int STATIC_VARIABLE_FOR_FINDING_DISCRIMINANT = 4;

    /**
     * Static variable used to find roots of square equation
     */
    private static final int STATIC_VARIABLE_FOR_FINDING_ROOTS = 2;

    @Override
    public void run() {
        String[] arrayOfTextVariables = new String[]{TEXT_FOR_VARIABLE_A, TEXT_FOR_VARIABLE_B, TEXT_FOR_VARIABLE_C};
        double[] arrayOfVariables = new double[3];
        for (int index = 0; index < arrayOfTextVariables.length; index++) {
            double variablePutByUser = readDouble(arrayOfTextVariables[index]);
            arrayOfVariables[index] = variablePutByUser;
        }

        if (checkIfItSquareEquation(arrayOfVariables[0]) == true) {
            checkNumberOfRootsAndSolveThem(arrayOfVariables);
        }

    }

    /**
     * Method which check if equation is square
     */
    private boolean checkIfItSquareEquation(double variableA) {
        if (variableA == 0.0) {
            System.out.println("Equation is not square, try running program again");
            return false;
        }
        return true;
    }

    /**
     * Method which finds discriminant
     **/
    private double findDiscriminants(double variableA, double variableB, double variableC) {
        return variableB * variableB - STATIC_VARIABLE_FOR_FINDING_DISCRIMINANT * variableA * variableC;
    }

    /**
     * Method which checks numbers of roots and print them to user
     */
    private void checkNumberOfRootsAndSolveThem(double[] arrayWithCoefficientsOfEquation) {
        double discriminant = findDiscriminants(arrayWithCoefficientsOfEquation[0], arrayWithCoefficientsOfEquation[1], arrayWithCoefficientsOfEquation[2]);
        if (discriminant > 0) {
            double root1 = findRoot(arrayWithCoefficientsOfEquation[0], Math.sqrt(discriminant), arrayWithCoefficientsOfEquation[1]);
            double root2 = findRoot(arrayWithCoefficientsOfEquation[0], -Math.sqrt(discriminant), arrayWithCoefficientsOfEquation[1]);
            System.out.println("There are two roots: " + root1 + " and " + root2);
        } else if (discriminant == 0) {
            double root = findRoot(arrayWithCoefficientsOfEquation[0], 0, arrayWithCoefficientsOfEquation[1]);
            System.out.println("There is one root: " + root);
        } else {
            System.out.println("There are no real roots");
        }
    }

    /**
     * Method used to find root of equation
     */
    private double findRoot(double variableA, double discriminant, double variableB) {
        return (-variableB + discriminant) / (STATIC_VARIABLE_FOR_FINDING_ROOTS * variableA);
    }


}

