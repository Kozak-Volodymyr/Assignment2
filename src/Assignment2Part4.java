import acm.graphics.GLabel;
import acm.graphics.GRect;
import com.shpp.cs.a.graphics.WindowProgram;

import java.awt.*;

public class Assignment2Part4 extends WindowProgram {
    //constants used to create flag
    public static final double FLAG_WIDTH = 300;
    public static final int FLAG_HEIGHT = 100;

    public void run(){
        drawColumnOfTheFlag(getWidth()/2-FLAG_WIDTH/2,getHeight()/2-FLAG_HEIGHT,FLAG_WIDTH,FLAG_HEIGHT,Color.WHITE,Color.BLACK);
        drawColumnOfTheFlag(getWidth()/2-FLAG_WIDTH/2,getHeight()/2,FLAG_WIDTH,FLAG_HEIGHT,Color.RED,Color.BLACK);
        addLabelText();
    }

    //used to create label with text and add it to window
    private void addLabelText() {
        GLabel gLabel = new GLabel("Flag of Poland",getWidth(),getHeight());;
        double valueOfLabel=gLabel.getWidth();
        gLabel= new GLabel("Flag of Poland",getWidth()-valueOfLabel,getHeight());
        add(gLabel);
    }

    // draw column of flag
    void drawColumnOfTheFlag(double x,double y,double width,double height,Color color,Color fillColor){
        GRect gUp=new GRect(x,y,width,height);
        gUp.setFilled(true);
        gUp.setFillColor(color);
        gUp.setColor(fillColor);
        add(gUp);
    }
}
