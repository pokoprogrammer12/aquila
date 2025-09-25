import javax.swing.*;
import java.awt.*;

public class App {

    JFrame frame = new JFrame("Aquila");
    Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();

    public App() {
        frame.setSize(screenSize.width, screenSize.height);
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setVisible(true);
    }

    public static void main(String[] args) {
        new App();
    }
}