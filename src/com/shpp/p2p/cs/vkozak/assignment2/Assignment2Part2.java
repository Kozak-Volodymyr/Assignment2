package com.shpp.p2p.cs.vkozak.assignment2;

import java.awt.Color;

/**
 * Task 2:create white rectangle in centers of four circles located at the ends of window
 **/
public class Assignment2Part2 extends SuperWindowProgram {
    public static final int APPLICATION_WIDTH = 200;
    public static final int APPLICATION_HEIGHT = 150;

    /**
     * Determine number of circles in our program
     */
    private static final int NUMBER_OF_CIRCLES = 4;

    /**
     * Determine color of background and rectangle
     */
    private static Color COLOR_OF_BACKGROUND_AND_RECTANGLE = Color.WHITE;

    /**
     * Determine color of circles
     */
    private static Color COLOR_OF_CIRCLES = Color.BLACK;


    @Override
    public void run() {
        setBackground(COLOR_OF_BACKGROUND_AND_RECTANGLE);
        setTitle("IllusoryContours");

        double sizeOfCircle = determineSizeOfOvalsBasedOnLesserVariable();
        double radiusOfCircle = sizeOfCircle / 2;

        populateWithOvals(sizeOfCircle);
        createRectangle(radiusOfCircle, radiusOfCircle, (getWidth() - sizeOfCircle), (getHeight() - sizeOfCircle), COLOR_OF_BACKGROUND_AND_RECTANGLE, true);

    }

    /**
     * Method used to find size of circles dynamically based on lesser variable of height or width
     */
    private double determineSizeOfOvalsBasedOnLesserVariable() {
        int lesserVariable = getWidth() > getHeight() ? getHeight() : getWidth();
        return (double) lesserVariable / NUMBER_OF_CIRCLES;
    }

    /**
     * Method used to create four circles at the ends of window
     */
    public void populateWithOvals(double sizeOfCircle) {
        for (int column = 0; column < NUMBER_OF_CIRCLES / 2; column++) {
            for (int row = 0; row < NUMBER_OF_CIRCLES / 2; row++) {
                createOvalWithColorOrFillColor(row * getWidth() - row * sizeOfCircle, column * getHeight() - column * sizeOfCircle, sizeOfCircle, sizeOfCircle, COLOR_OF_CIRCLES, true);
            }
        }
    }


}
