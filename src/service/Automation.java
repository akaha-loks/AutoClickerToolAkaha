package service;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

import exceptions.IterationsEmptyException;
import models.Clicker;
import models.Iteration;

public class Automation {

    private Clicker clicker;
    private ArrayList<Iteration> iterations = new ArrayList<>();

    private AtomicBoolean isRun = new AtomicBoolean(false);
    private Thread runThread;

    private boolean isLoop = false;


    public Automation(Clicker clicker){
        this.clicker = clicker;
    }


    public void start() throws IterationsEmptyException{

        if(isRun.get()){
            System.out.println("\nПоток уже запущен");
            return;
        }

        if(iterations.isEmpty()){
            throw new IterationsEmptyException();
        }

        isRun.set(true);

        System.out.println("\nСценарий успешно запущен!");

        runThread = new Thread(this::execute);
        runThread.start();
    }

    public void stop(){

        isRun.set(false);
        
        if(runThread != null){
            runThread.interrupt();
        }

        System.out.println("\nСценарий успешно остановлен");
    }

    private void execute(){

        try{
            do{
                int index = 1;

                for (Iteration i: iterations) {
                    
                    if(!isRun.get()){
                        return;
                    }

                    clicker.clickAt(i.getX(), i.getY());
                    System.out.println(index + " клик: x = " + i.getX() + " | y = " + i.getY());

                    try{
                        Thread.sleep(i.getDelay() * 1000L);
                        index++;
                    }
                    catch(InterruptedException e){
                        return;
                    }
                }

            } while(isLoop && isRun.get());
        } finally{
            isRun.set(false);
        }
    }

    public void addIteration(Iteration iteration){
        
        if(isRunningBlocked()) return;
        if(isIterationNull(iteration)) return;

        iterations.add(iteration);

        System.out.println("\nИтерация успешно добавлен!");
    }

    public void editIteration(int index, Iteration iteration){

        if(isRunningBlocked()) return;
        if(!hasIteration(index)) return;
        if(isIterationNull(iteration)) return;

        iterations.set(index, iteration);

        System.out.println("\nИтерация успешно отредактирован!");
    }

    public void removeIteration(int index){
        
        if(isRunningBlocked()) return;
        if(!hasIteration(index)) return;

        iterations.remove(index);

        System.out.println("\nИтерация успешно удален!");
    }

    public ArrayList<Iteration> getIterations(){
        return this.iterations;
    }

    public boolean getLoop(){
        return isLoop;
    }

    public void setLoop(boolean isLoop){
        this.isLoop = isLoop;
    }

    public boolean hasIteration(int index){
        if(index < 0 || index >= iterations.size()){
            System.out.println("\nТакой итерации не существует!");
            return false;
        }
        return true;
    }

    private boolean isRunningBlocked(){
        if(isRun.get()){
            System.out.println("\nСценарий запущен, редактирование невозможно. Остановите сценарий!");
            return true;
        }
        return false;
    }

    private boolean isIterationNull(Iteration iteration){
        if(iteration == null){
            System.out.println("\nИтерация не должна быть пустой!");
            return true;
        }
        return false;
    }
}
