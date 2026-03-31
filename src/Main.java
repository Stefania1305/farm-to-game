import javax.swing.*;

public class Main {

    public static void main(String[] args) {

        JFrame window = new JFrame("Farm to Game");

        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.add(new StartPanel(window));

        window.pack();
        window.setLocationRelativeTo(null);
        window.setVisible(true);

    }

}