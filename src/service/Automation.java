package service;

import java.util.ArrayList;
import models.Iteration;
import models.Clicker;

public class Automation {

    private Clicker clicker;
    private ArrayList<Iteration> iterations = new ArrayList<>();

    public Automation(Clicker clicker){
        this.clicker = clicker;
    }

    public void addIteration(Iteration iteration){
        
        if(iteration == null){
            System.out.println("\nИтерация не может быть пустой!");
            return;
        }
        iterations.add(iteration);
    }

    public void editIteration(int index, int x, int y, int delay){

        if(index < 0 || index >= iterations.size()){
            System.out.println("\nТакой итерации не существует!");
            return;
        }

        Iteration newIteration = new Iteration(x, y, delay);
        iterations.set(index, newIteration);
    }

    public void removeIteration(int index){
        
        if(index < 0 || index >= iterations.size()){
            System.out.println("\nТакой итерации не существует!");
            return;
        }

        iterations.remove(index);
    }

    public ArrayList<Iteration> getIterations(){
        return this.iterations;
    }
}
