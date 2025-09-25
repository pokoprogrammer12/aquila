import javax.swing.*;
import java.awt.*;

public class App {

    JFrame frame = new JFrame("Aquila");
    Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();

    public App() {
        //frame set up
        frame.setSize(screenSize.width, screenSize.height);
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //icon
        ImageIcon img = new ImageIcon("src/img/icon.png");
        frame.setIconImage(img.getImage());
    }
}