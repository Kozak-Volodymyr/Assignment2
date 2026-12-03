package com.shpp.p2p.cs.vkozak.assignment2;

import acm.graphics.GRect;
import com.shpp.cs.a.graphics.WindowProgram;

import java.awt.*;

/**
 * Task 5:create optical illusion by making rows and columns of black squares
 **/
public class Assignment2Part5 extends WindowProgram {
    private static final int NUM_ROWS = 5;
    private static final int NUM_COLS = 6;

    /* The width and height of each box. */
    private static final double BOX_SIZE = 40;

    /* The horizontal and vertical spacing between the boxes. */
    private static final double BOX_SPACING = 10;

    @Override
    public void run() {

        /* Variables used to get center of illusion */
        double centerX = getWidth()/2 - NUM_ROWS/2 * (BOX_SIZE + BOX_SPACING);
        double centerY = getHeight()/2 - NUM_COLS/2 * (BOX_SIZE + BOX_SPACING);

        /* Iterate over columns and populate them with row */
        for (int j = 0; j < NUM_COLS; j++) {
            makeLineOfSquares(j, centerX, centerY);
        }
    }

    /**
     * Method which create line of squares using number of column and center of illusion
     **/
    private void makeLineOfSquares(int j, double centerX, double centerY) {
        for (int i = 0; i < NUM_ROWS; i++) {
            makeOneSquare(centerX + i * (BOX_SPACING + BOX_SIZE), centerY + j * (BOX_SPACING + BOX_SIZE));
        }
    }

    /**
     * Method which create square and add it to canvas
     **/
    private void makeOneSquare(double x, double y) {
        GRect oneSquare = new GRect(x, y, BOX_SIZE, BOX_SIZE);
        oneSquare.setFilled(true);
        oneSquare.setFillColor(Color.BLACK);
        add(oneSquare);
    }
}
