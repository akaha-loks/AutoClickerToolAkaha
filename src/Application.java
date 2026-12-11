import java.util.ArrayList;
import java.util.Scanner;

import exceptions.IterationsEmptyException;
import models.Clicker;
import models.Iteration;
import service.Automation;


public class Application {

    private boolean isRun = true;
    private Scanner scanner = new Scanner(System.in);
    private Automation automation;
    private Clicker clicker;

    public Application(Automation automation, Clicker clicker){
        this.automation = automation;
        this.clicker = clicker;
    }

    public void run(){
        
        System.out.println("\nApplication started!");

        String input;

        while (isRun){

            System.out.println();
            showIterations(automation.getIterations());
            printMenu();
            input = scanner.nextLine();

            switch (input){
                case "1":
                    try{
                        automation.start();
                    }catch(IterationsEmptyException e){
                        System.out.println("\nСценарий не может быть пустым!");
                    }
                    break;
                case "2":
                    automation.stop();
                    break;
                case "3":
                    clicker.getMousePos();
                    break;
                case "4":
                    automation.addIteration(writeIteration());
                    break;
                case "5":
                    int index = readInt("\nВведите номер итерации для редактирования: ") - 1;
                    if(!automation.hasIteration(index))
                        break;
                    automation.editIteration(index, writeIteration());
                    break;
                case "6":
                    index = readInt("\nВведите номер итерации для удаления: ") - 1;
                    if(!automation.hasIteration(index))
                        break;
                    automation.removeIteration(index);
                    break;
                case "7":
                    if(automation.getLoop()){
                        automation.setLoop(false);
                        System.out.println("\nВыключено бесконечное повторение сценария");
                    }
                    else{
                        automation.setLoop(true);
                        System.out.println("\nВключено бесконечное повторение сценария");
                    }
                    break;
                case "0":
                    automation.stop();
                    isRun = false;
                    System.out.println("\nПрограмма завершена!");
                    break;
                default:
                    System.out.println("\nНекорректная команда, повторите попытку!");
                    break;
            }
        }
    }

    private void showIterations(ArrayList<Iteration> iterations){

        String fmt = "- %s) итерация: x: %s | y: %s | задержка: %s\n";
        int index = 1;
        for (Iteration i : iterations) {
            System.out.printf(fmt, index, i.getX(), i.getY(), i.getDelay());
            index++;
        }
    }

    private Iteration writeIteration() {
        
        System.out.println("\nЗаполните:");
        int x = readInt("x: ");
        int y = readInt("y: ");
        int delay = readInt("задержка (сек): ");

        if (delay < 0) {
            System.out.println("\nЗадержка не может быть отрицательной, установлено 0.");
            delay = 0;
        }

        return new Iteration(x, y, delay);
    }

    private int readInt(String prompt) {

        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("\nОшибка: введите целое число!");
            }
        }
    }

    private void printMenu() {

        String loopStatus = automation.getLoop() ? "ВКЛ" : "ВЫКЛ";
        String menu = String.join("\n",
                "",
                "=== МЕНЮ ===",
                "1) Запустить сценарий",
                "2) Остановить сценарий",
                "3) Получить позицию мыши",
                "4) Добавить итерацию",
                "5) Редактировать итерацию",
                "6) Удалить итерацию",
                "7) Повтор сценария: " + loopStatus,
                "",
                "0) Выйти из программы"
        );
        System.out.println(menu);
    }
}