import java.util.Scanner;

import service.Automation;


public class Application {

    private boolean isRun = true;
    private Scanner scanner = new Scanner(System.in);
    private Automation automation;

    public Application(Automation automation){
        this.automation = automation;
    }

    public void run(){
        
        System.out.println("Application started!");

        String input;

        while (isRun) {

            System.out.println("\nВведите функцию: \n1) Получить позицию мыши; \n0) Выйти из программы.\n");
            input = scanner.nextLine();

            switch (input) {
                case "1":
                    //automation..getMousePos();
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