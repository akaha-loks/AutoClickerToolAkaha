import models.Clicker;
import service.Automation;


public class Main{
    
    public static void main(String[] args) {

        Clicker clicker = new Clicker();

        Automation automation = new Automation(clicker);

        Application app = new Application(automation, clicker);

        app.run();
    }
}