package com.shpp.p2p.cs.vkozak.assignment2;

import java.awt.*;

/**
 * Task 3:create method drawPaw, when given rest of code
 **/
public class Assignment2Part3 extends SuperWindowProgram {
    public static final int APPLICATION_WIDTH = 270;
    public static final int APPLICATION_HEIGHT = 220;

    /**
     * Specify color of paw
     */
    static final Color COLOR_OF_PAW = Color.BLACK;

    /**
     * Number of toes in our program
     */
    static final int NUMBER_OF_TOES = 3;
    /* Constants controlling the relative positions of the
     * three toes to the upper-left corner of the pawprint.
     */
    static final double FIRST_TOE_OFFSET_X = 0;
    static final double FIRST_TOE_OFFSET_Y = 20;
    static final double SECOND_TOE_OFFSET_X = 30;
    static final double SECOND_TOE_OFFSET_Y = 0;
    static final double THIRD_TOE_OFFSET_X = 60;
    static final double THIRD_TOE_OFFSET_Y = 20;

    /* The pos of the heel relative to the upper-left
     * corner of the pawprint.
     */
    static final double HEEL_OFFSET_X = 20;
    static final double HEEL_OFFSET_Y = 40;

    /* Each toe is an oval with this width and height. */
    static final double TOE_WIDTH = 20;
    static final double TOE_HEIGHT = 30;

    /* The heel is an oval with this width and height. */
    static final double HEEL_WIDTH = 40;
    static final double HEEL_HEIGHT = 60;

    @Override
    public void run() {
        setTitle("Pawprints");
        drawPaw(20, 20);
        drawPaw(180, 70);
    }

    /**
     * Draws a pawprint. The parameters should specify the upper-left corner of the
     * bounding box containing that pawprint.
     *
     * @param x The x coord of the up-left corner of the bounding box for the pawprint.
     * @param y The y coord of the up-left corner
     */
    private void drawPaw(double x, double y) {
        double[] offsetX = new double[]{FIRST_TOE_OFFSET_X, SECOND_TOE_OFFSET_X, THIRD_TOE_OFFSET_X};
        double[] offsetY = new double[]{FIRST_TOE_OFFSET_Y, SECOND_TOE_OFFSET_Y, THIRD_TOE_OFFSET_Y};

        /* Cycle used to create toes based on number of toes */
        for (int i = 0; i < NUMBER_OF_TOES; i++) {
            createOvalWithColorOrFillColor(x + offsetX[i], y + offsetY[i], TOE_WIDTH, TOE_HEIGHT, COLOR_OF_PAW, true);
        }
        createOvalWithColorOrFillColor(x + HEEL_OFFSET_X, y + HEEL_OFFSET_Y, HEEL_WIDTH, HEEL_HEIGHT, COLOR_OF_PAW, true); //create heel of paw
    }

}
