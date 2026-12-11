import java.util.Scanner;

import models.Clicker;


public class Application {

    private boolean isRun = true;
    private Scanner scanner = new Scanner(System.in);
    private Clicker clicker = new Clicker();

    public void run(){
        
        System.out.println("Application started!");

        String input;

        while (isRun) {

            System.out.println("\nВведите функцию: \n1) Получить позицию мыши; \n0) Выйти из программы.\n");
            input = scanner.nextLine();

            switch (input) {
                case "1":
                    clicker.getMousePos();
                    break;
                case "0":
                    isRun = false;
                    System.out.println("\nПрограмма завершена!");
                    break;
                default:
                    System.out.println("\nНекорректная команда, повторите попытку!");
                    break;
            }
        }
    }
}