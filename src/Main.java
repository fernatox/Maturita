import controllers.MainController;
import view.MainForm;

public class Main {
    public static void main(String[] args) {
        MainForm mainForm = new MainForm();
        MainController mc = new MainController(mainForm);
    }
}
