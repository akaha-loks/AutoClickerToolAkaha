package models;

public class Iteration {
    
    private int x;
    private int y;
    private int delay;

    public Iteration(int x, int y, int delay){
        this.x = x;
        this.y = y;
        this.delay = delay;
    }

    public int getX(){
        return x;
    }

    public void setX(int x){
        this.x = x;
    }

    public int getY(){
        return y;
    }

    public void setY(int y){
        this.y = y;
    }

    public int getDelay(){
        return delay;
    }

    public void setDelay(int delay){
        this.delay = delay;
    }
}