package com.shpp.p2p.cs.vkozak.assignment2;

import acm.graphics.GLabel;
import acm.graphics.GRect;
import com.shpp.cs.a.graphics.WindowProgram;

import java.awt.*;

/**
 * Task 4:create flag and label it at the right end of window
 **/
public class Assignment2Part4 extends WindowProgram {
    /* Constraints used to create flag, users can change them*/
    private static final double FLAG_WIDTH = 300;
    private static final int FLAG_HEIGHT = 100;

    @Override
    public void run() {
        drawColumnOfTheFlag((getWidth() - FLAG_WIDTH) / 2, getHeight() / 2 - FLAG_HEIGHT, FLAG_WIDTH, FLAG_HEIGHT, Color.WHITE, Color.BLACK);
        drawColumnOfTheFlag((getWidth() - FLAG_WIDTH) / 2, getHeight() / 2, FLAG_WIDTH, FLAG_HEIGHT, Color.RED, Color.BLACK);
        addLabelText();
    }

    /**
     * Label created flag at the right end of window
     **/
    private void addLabelText() {
        GLabel gLabel = new GLabel("Flag of Poland", getWidth(), getHeight());

        /* Variable used to get width of text label */
        double valueOfLabel = gLabel.getWidth();
        gLabel = new GLabel("Flag of Poland", getWidth() - valueOfLabel, getHeight());
        add(gLabel);
    }

    /**
     * Method used to draw part of flag
     **/
    private void drawColumnOfTheFlag(double x, double y, double width, double height, Color color, Color fillColor) {
        GRect gPartOfFlag = new GRect(x, y, width, height);
        gPartOfFlag.setFilled(true);
        gPartOfFlag.setFillColor(color);

        /* Used to create border of flag */
        gPartOfFlag.setColor(fillColor);
        add(gPartOfFlag);
    }
}
