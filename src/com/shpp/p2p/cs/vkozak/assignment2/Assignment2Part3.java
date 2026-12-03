package com.shpp.p2p.cs.vkozak.assignment2;

import acm.graphics.GOval;
import com.shpp.cs.a.graphics.WindowProgram;

import java.awt.*;

/**
 * Task 3:create method drawPaw, when given rest of code
 **/
public class Assignment2Part3 extends WindowProgram {
    /* Constants controlling the relative positions of the
     * three toes to the upper-left corner of the pawprint.
     *
     * (Yes, I know that actual pawprints have four toes.
     * Just pretend it's a cartoon animal. ^_^)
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

    /* The default W and H of the window. These constants will tell Java to
     * create a window whose size is *approximately* given by these dimensions. You should
     * not directly use these constants in your program; instead, use getWidth() and
     * getHeight(), which return the *exact* width and height of the window.
     */
    public static final int APPLICATION_WIDTH = 270;
    public static final int APPLICATION_HEIGHT = 220;

    @Override
    public void run() {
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
        populateWithToes(x, y);
        addHeel(x, y);
    }

    /**
     * Method used to add heel to paw
     **/
    private void addHeel(double x, double y) {
        double halfWidth = HEEL_WIDTH / 4;
        double halfHeight = HEEL_HEIGHT / 4;
        GOval g = new GOval(x + HEEL_OFFSET_X - halfWidth, y + HEEL_OFFSET_Y - halfHeight, HEEL_WIDTH, HEEL_HEIGHT);
        g.setFilled(true);
        g.setFillColor(Color.BLACK);
        add(g);
    }

    /**
     * draws 3 toes
     **/
    private void populateWithToes(double x, double y) {
        double halfWidth = TOE_WIDTH / 2;
        double halfHeight = TOE_HEIGHT / 2;
        double[] offsetX = new double[]{FIRST_TOE_OFFSET_X, SECOND_TOE_OFFSET_X, THIRD_TOE_OFFSET_X};
        double[] offsetY = new double[]{FIRST_TOE_OFFSET_Y, SECOND_TOE_OFFSET_Y, THIRD_TOE_OFFSET_Y};
        for (int i = 0; i < 3; i++) {
            addToe(x + offsetX[i] - halfWidth, y + offsetY[i] - halfHeight);
        }
    }

    /**
     * general method for creating toe and adding it to canvas
     **/
    private void addToe(double x, double y) {
        GOval g1 = new GOval(x, y, TOE_WIDTH, TOE_HEIGHT);
        g1.setFillColor(Color.BLACK);
        g1.setFilled(true);
        add(g1);
    }
}
