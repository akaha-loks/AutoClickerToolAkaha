package models;

import java.awt.Robot;
import java.awt.event.InputEvent;
import java.awt.AWTException;
import java.awt.MouseInfo;
import java.awt.Point;

public class Clicker {

    private Robot robot;

    public Clicker() {
        try{
            robot = new Robot();
        }catch(AWTException e){
            System.out.println("Не удалось создать Robot");
        }
    }

    public Point getMousePos(){

        Point point = MouseInfo.getPointerInfo().getLocation();
        System.out.println(point.x + ", " + point.y);
        return point;
    }

    public void mouseMove(int x, int y){

        robot.mouseMove(x, y);
    }

    public void click(){

        robot.mousePress(InputEvent.BUTTON1_DOWN_MASK);
        robot.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);
        System.out.println("Click!");
    }

    public void clickAt(int x, int y, int delay){
        
        mouseMove(x, y);
        robot.delay(delay);
        click();
    }
}