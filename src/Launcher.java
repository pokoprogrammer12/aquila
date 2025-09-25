import javax.swing.*;

public class Launcher {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                //Launch and show the application
                new App().frame.setVisible(true);
            }
        });

    }
}
