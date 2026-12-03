package com.shpp.p2p.cs.vkozak.assignment2;

import acm.graphics.GOval;
import com.shpp.cs.a.graphics.WindowProgram;

import java.awt.*;

/**
 * Task 6:create caterpillar
 **/
public class Assignment2Part6 extends WindowProgram {

    /* Configuration of size and number of circles in caterpillar */
    private static final int NUMBER_OF_CIRCLES = 10;
    private static final int SIZE_OF_CIRCLES = 100;

    /* Variables used to put start position */
    private static final int START_POSITION_X = 30;
    private static final int START_POSITION_Y = 30;

    /* Variable to put distance between lower and higher circles */
    private static final int OFFSET_Y = 10;

    private static final Color COLOR_OF_CIRCLES = Color.RED;
    private static final Color FILL_COLOR_OF_CIRCLES = Color.GREEN;

    @Override
    public void run() {
        for (int j = 0; j < NUMBER_OF_CIRCLES; j++) {
            makeOneCircle(j);
        }
    }

    /**
     * Method used to calculate position of caterpillar circle
     **/
    private void makeOneCircle(int j) {
        double calculatedX = START_POSITION_X + j * SIZE_OF_CIRCLES / 2;
        double calculatedY = START_POSITION_Y + OFFSET_Y;
        calculatedY = checkIfItEvenCircleOfCaterpillar(j, calculatedY);
        makeCircle(calculatedX, calculatedY);
    }

    /**
     * Method used to create circle of caterpillar
     **/
    private void makeCircle(double calculatedX, double calculatedY) {
        GOval gOval = new GOval(calculatedX, calculatedY, SIZE_OF_CIRCLES, SIZE_OF_CIRCLES);
        gOval.setFilled(true);
        gOval.setColor(COLOR_OF_CIRCLES);
        gOval.setFillColor(FILL_COLOR_OF_CIRCLES);
        add(gOval);
    }

    /**
     * Check if it even circle of caterpillar and change position of it's Y
     **/
    private static double checkIfItEvenCircleOfCaterpillar(int j, double calculatedY) {
        if (j % 2 == 0) {
            calculatedY = START_POSITION_Y - OFFSET_Y;
        }
        return calculatedY;
    }
}
