package com.shpp.p2p.cs.vkozak.assignment2;

import acm.graphics.GRect;
import com.shpp.cs.a.graphics.WindowProgram;

import java.awt.*;

/**
 * Task 5:create optical illusion by making rows and columns of black squares
 **/
public class Assignment2Part5 extends SuperWindowProgram {
    private static final int NUM_ROWS = 5;
    private static final int NUM_COLS = 6;

    /**
     * The width and height of each box.
     */
    private static final double BOX_SIZE = 40;

    /**
     * The horizontal and vertical spacing between the boxes.
     */
    private static final double BOX_SPACING = 10;

    /**
     * Set color of Boxes
     */
    private static final Color COLOR_OF_BOXES = Color.BLACK;

    @Override
    public void run() {

        setTitle("BoxesIllusion");

        /* Variables used to get start position of illusion */
        double startPositionOfFigureByX = getWidth() / 2.0 - ((NUM_COLS * BOX_SIZE) + ((NUM_COLS - 1) * BOX_SPACING)) / 2.0;
        double startPositionOfFigureByY = getHeight() / 2.0 - ((NUM_ROWS * BOX_SIZE) + ((NUM_ROWS - 1) * BOX_SPACING)) / 2.0;

        /* Iterate over columns and populate them with rows */
        for (int rows = 0; rows < NUM_ROWS; rows++) {
            makeRowOfSquares(rows, startPositionOfFigureByX, startPositionOfFigureByY);
        }
    }

    /**
     * Method which create row of squares using number of column and start position of illusion
     **/
    private void makeRowOfSquares(int row, double startPositionOfFigureByX, double startPositionOfFigureByY) {
        for (int column = 0; column < NUM_COLS; column++) {
            createRectangle(startPositionOfFigureByX + column * (BOX_SPACING + BOX_SIZE), startPositionOfFigureByY + row * (BOX_SPACING + BOX_SIZE), BOX_SIZE, BOX_SIZE, COLOR_OF_BOXES, true);
        }
    }


}
