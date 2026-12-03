package com.shpp.p2p.cs.vkozak.assignment2;

import acm.graphics.GOval;
import acm.graphics.GRect;
import com.shpp.cs.a.graphics.WindowProgram;

import java.awt.*;

/**
 * Task 2:create white rectangle in centers of four circles located at the ends of window
 **/
public class Assignment2Part2 extends WindowProgram {

    /* Constant which can be changed by user and determine size of circles*/
    private static final int OVALS_SIZE = 50;

    /* Constant which calculated by dividing size by 2 and inflict oval's center*/
    private static final int OVALS_CENTER = OVALS_SIZE / 2;

    @Override
    public void run() {
        populateWithOvals();
        createRectangle((getWidth() - OVALS_SIZE) , (getHeight() - OVALS_SIZE));

    }

    /**
     * Method used to create four circles at the ends of window
     **/
    public void populateWithOvals() {
        createOvals(getWidth() - getWidth(), getHeight() - getHeight(), OVALS_SIZE, OVALS_SIZE);
        createOvals(getWidth() - OVALS_SIZE, getHeight() - OVALS_SIZE, OVALS_SIZE, OVALS_SIZE);
        createOvals(getWidth() - OVALS_SIZE, getHeight() - getHeight(), OVALS_SIZE, OVALS_SIZE);
        createOvals(getWidth() - getWidth(), getHeight() - OVALS_SIZE, OVALS_SIZE, OVALS_SIZE);
    }

    /**
     * Method used to create circle
     **/
    private void createOvals(int x, int y, int width, int height) {
        GOval g = new GOval(x, y, width, height);
        g.setFillColor(Color.BLACK);
        g.setFilled(true);
        add(g);
    }

    /**
     * Method used to create rectangle
     **/
    private void createRectangle(int width, int height) {
        GRect r = new GRect(OVALS_CENTER, OVALS_CENTER, width, height);
        r.setColor(Color.WHITE);
        r.setFillColor(Color.WHITE);
        r.setFilled(true);
        add(r);
    }
}
