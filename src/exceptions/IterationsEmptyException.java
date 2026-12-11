package exceptions;

public class IterationsEmptyException extends Exception{

    public IterationsEmptyException(){
        super("Итерация не может быть пустой!");
    }
}