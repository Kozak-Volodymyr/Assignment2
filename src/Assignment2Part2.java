import acm.graphics.GOval;
import acm.graphics.GRect;
import com.shpp.cs.a.graphics.WindowProgram;

import java.awt.*;

public class Assignment2Part2 extends WindowProgram {

    public static final int APPLICATION_WIDTH = 300;
    public static final int APPLICATION_HEIGHT = 300;

    public static final int OVALS_SIZE=50;
    //used to find centers of circles
    public static final int OVALS_CENTER=OVALS_SIZE/2;


    public void run() {
        populateWithOvals();
        createRectangle(OVALS_CENTER,OVALS_CENTER,(getWidth()-OVALS_CENTER)-OVALS_CENTER,(getHeight()-OVALS_CENTER)-OVALS_CENTER);

    }

    //create four circles at the ends of window
    public void populateWithOvals(){
        createOvals(getWidth() - getWidth(), getHeight() - getHeight(), OVALS_SIZE, OVALS_SIZE);
        createOvals(getWidth() - OVALS_SIZE, getHeight() - OVALS_SIZE, OVALS_SIZE, OVALS_SIZE);
        createOvals(getWidth() - OVALS_SIZE, getHeight() - getHeight(), OVALS_SIZE, OVALS_SIZE);
        createOvals(getWidth()-getWidth(), getHeight()-OVALS_SIZE, OVALS_SIZE, OVALS_SIZE);
    }

    //create one circle
    public void createOvals(int x, int y, int width, int height){
        GOval g = new GOval(x,y,width,height);
        g.setFillColor(Color.BLACK);
        g.setFilled(true);
        add(g);
    }

    //create one rectangle
    public void createRectangle(int x, int y, int width, int height){
        GRect r = new GRect(x,y,width,height);
        r.setColor(Color.WHITE);
        r.setFillColor(Color.WHITE);
        r.setFilled(true);
        add(r);
    }
}
