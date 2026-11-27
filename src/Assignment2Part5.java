import acm.graphics.GRect;
import com.shpp.cs.a.graphics.WindowProgram;

import javax.swing.*;
import java.awt.*;

public class Assignment2Part5 extends WindowProgram {
    private static final int NUM_ROWS = 5;
    private static final int NUM_COLS = 6;

    /* The width and height of each box. */
    private static final double BOX_SIZE = 40;

    /* The horizontal and vertical spacing between the boxes. */
    private static final double BOX_SPACING = 10;

    public void run() {
        //used to center boxex
        double centerX=getWidth()/2-NUM_ROWS/2*(BOX_SIZE+BOX_SPACING);
        double centerY=getHeight()/2-NUM_COLS/2*(BOX_SIZE+BOX_SPACING);
        for(int j = 0; j < NUM_COLS; j++) {
            makeLineOfSquares(j,centerX,centerY);
        }
    }
    //makes one line of boxex
    public void makeLineOfSquares(int j,double centerX,double centerY) {
        for (int i = 0; i < NUM_ROWS; i++) {
            makeOneBox(centerX+i*BOX_SPACING+i*BOX_SIZE,centerY+j*BOX_SPACING+j*BOX_SIZE);
        }
    }

    public void makeOneBox(double x, double y) {
        GRect oneSquare = new GRect(x,y, BOX_SIZE, BOX_SIZE);
        oneSquare.setFilled(true);
        oneSquare.setFillColor(Color.BLACK);
        add(oneSquare);
    }
}
