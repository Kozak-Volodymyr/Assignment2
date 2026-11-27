import acm.graphics.GOval;
import com.shpp.cs.a.graphics.WindowProgram;

import java.awt.*;

public class Assignment2Part6 extends WindowProgram {
    //configuration of size and number of circles
    private static final int NUMBER_OF_CIRCLES=10;
    private static final int SIZE_OF_CIRCLES=100;

    //to put start position
    private static final int START_POSITION_OFFSET_X=30;
    private static final int START_POSITION_OFFSET_Y=30;

    //distance between lower and higher circles
    private static final int OFFSET_Y=10;

    private static final Color COLOR_OF_CIRCLES= Color.RED;
    private static final Color FILL_COLOR_OF_CIRCLES=Color.GREEN;

    public void run(){
        for(int j = 0; j < NUMBER_OF_CIRCLES; j++){
            makeOneCircle(j);
        }
    }

    //used to create circle and make it robust
    public void makeOneCircle(int j){
        double calculatedX=START_POSITION_OFFSET_X+j*SIZE_OF_CIRCLES/2;
        double calculatedY=START_POSITION_OFFSET_Y+OFFSET_Y;

        if(j%2==0){
            calculatedY=START_POSITION_OFFSET_Y-OFFSET_Y;
        }

        GOval gOval=new GOval(calculatedX,calculatedY,SIZE_OF_CIRCLES,SIZE_OF_CIRCLES);
        gOval.setFilled(true);
        gOval.setColor(COLOR_OF_CIRCLES);
        gOval.setFillColor(FILL_COLOR_OF_CIRCLES);
        add(gOval);
    }
}
