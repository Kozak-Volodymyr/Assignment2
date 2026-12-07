package com.shpp.p2p.cs.vkozak.assignment2;

import acm.graphics.GLabel;
import acm.graphics.GRect;
import com.shpp.cs.a.graphics.WindowProgram;

import java.awt.*;

/**
 * Task 4:create flag and label it at the right end of window
 **/
public class Assignment2Part4 extends SuperWindowProgram {

    /**
     * Constraint used to create flag, users can specify flag's width
     */
    private static final double FLAG_WIDTH = 300;

    /**
     * Constraint used to create flag, users can specify flag's height
     */
    private static final double FLAG_HEIGHT_OF_COLUMN = 100;

    /**
     * Constraint used to specify number of columns in flag
     */
    private static final int COLUMNS_OF_FLAG = 2;

    /**
     * Specify color of upper column of flag
     */
    private static final Color COLOR_OF_UPPER_COLUMN_OF_FLAG = Color.WHITE;

    /**
     * Specify color of lower column of flag
     */
    private static final Color COLOR_OF_LOWER_COLUMN_OF_FLAG = Color.RED;

    /**
     * Specify color of background of canvas
     */
    private static final Color COLOR_OF_BACKGROUND = Color.GRAY;

    @Override
    public void run() {
        setTitle("Flag");
        setBackground(COLOR_OF_BACKGROUND);
        Color[] colors = new Color[]{COLOR_OF_UPPER_COLUMN_OF_FLAG, COLOR_OF_LOWER_COLUMN_OF_FLAG};

        /* Use cycle to draw columns based on their number*/
        for (int col = 0; col < COLUMNS_OF_FLAG; col++) {
            createRectangle(((double) getWidth() / 2 - FLAG_WIDTH / 2.0), ((double) getHeight() / 2 - ((1 - col) * FLAG_HEIGHT_OF_COLUMN)), FLAG_WIDTH, FLAG_HEIGHT_OF_COLUMN, colors[col], true);
        }
        addLabelText();
    }

    /**
     * Label created flag at the right end of window
     **/
    private void addLabelText() {
        GLabel labelOfFlag = new GLabel("Flag of Poland");
        /* Variable used to get width of text label */
        double valueOfLabel = labelOfFlag.getWidth();
        labelOfFlag.setLocation((getWidth() - valueOfLabel), getHeight() - labelOfFlag.getDescent());
        add(labelOfFlag);
    }

}
