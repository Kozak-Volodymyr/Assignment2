package com.shpp.p2p.cs.vkozak.assignment2;

import acm.graphics.GOval;
import com.shpp.cs.a.graphics.WindowProgram;

import java.awt.*;

/**
 * Task 6:create caterpillar
 **/
public class Assignment2Part6 extends SuperWindowProgram {

    /** Number of circles in caterpillar */
    private static final int NUMBER_OF_CIRCLES = 10;

    /** Size of circles in caterpillar */
    private static final int SIZE_OF_CIRCLES = 100;

    /** Variable used to put start position of caterpillar by X */
    private static final int START_POSITION_X = 30;

    /** Variable used to put start position of caterpillar by Y */
    private static final int START_POSITION_Y = 30;

    /** Variable to put distance between lower and higher circles */
    private static final int OFFSET_Y = 20;

    /** Variable to set color of border of circles */
    private static final Color COLOR_OF_CIRCLES = Color.RED;

    /** Variable to set fill color of circles */
    private static final Color FILL_COLOR_OF_CIRCLES = Color.GREEN;

    private static final double RADIUS_OF_CIRCLE = SIZE_OF_CIRCLES / 2.0;

    @Override
    public void run() {
        setTitle("Caterpillar");
        for (int numberOfCircle = 0; numberOfCircle < NUMBER_OF_CIRCLES; numberOfCircle++) {
            calculatePositionAndMakeOneCircle(numberOfCircle);
        }
    }

    /**
     * Method used to calculate position of caterpillar circle
     **/
    private void calculatePositionAndMakeOneCircle(int numberOfCircle) {
        double calculatedX = START_POSITION_X + numberOfCircle * RADIUS_OF_CIRCLE;
        double calculatedY = START_POSITION_Y - OFFSET_Y;
        if(checkIfItEvenCircleOfCaterpillar(numberOfCircle)){
            calculatedY=START_POSITION_Y;
        }

        createOvalWithBorderAndFillColor(calculatedX,calculatedY,SIZE_OF_CIRCLES,SIZE_OF_CIRCLES,COLOR_OF_CIRCLES,FILL_COLOR_OF_CIRCLES);
    }


    /**
     * Check if it even circle of caterpillar
     **/
    private static boolean checkIfItEvenCircleOfCaterpillar(int numberOfCircle) {
        if (numberOfCircle % 2 == 0) {
            return true;
        }
        return false;
    }
}
