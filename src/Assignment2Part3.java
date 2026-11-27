import acm.graphics.GOval;
import com.shpp.cs.a.graphics.WindowProgram;

import java.awt.*;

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
    void drawPaw(double x, double y) {
        populateWithToes(x,y);
        addHeel(x,y);
    }

    //add heel to paw
    private void addHeel(double x,double y) {
        double halfWidth = HEEL_WIDTH/4;
        double halfHeight = HEEL_HEIGHT/4;
        GOval g = new GOval(x+HEEL_OFFSET_X-10, y+HEEL_OFFSET_Y-15, HEEL_WIDTH, HEEL_HEIGHT);

        g.setFilled(true);
        g.setFillColor(Color.BLACK);
        add(g);
    }

    //draw three toes and calculate they positions
    void populateWithToes(double x, double y) {
        double halfWidth=TOE_WIDTH/2;
        double halfHeight=TOE_HEIGHT/2;
        addToes(x+FIRST_TOE_OFFSET_X-halfWidth,y+FIRST_TOE_OFFSET_Y-halfHeight,TOE_WIDTH,TOE_HEIGHT);
        addToes(x+SECOND_TOE_OFFSET_X-halfWidth,y+SECOND_TOE_OFFSET_Y-halfHeight,TOE_WIDTH,TOE_HEIGHT);
        addToes(x+THIRD_TOE_OFFSET_X-halfWidth,y+THIRD_TOE_OFFSET_Y-halfHeight,TOE_WIDTH,TOE_HEIGHT);
    }

    //used to create toe
    void addToes(double x, double y,double width,double height) {
        GOval g1 = new GOval(x, y, width, height);
        g1.setFillColor(Color.BLACK);
        g1.setFilled(true);
        add(g1);
    }
}
