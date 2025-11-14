import javax.swing.*;
import java.awt.*;

public class MainWindow {
    private JFrame window;

    public MainWindow() {
        int WIDTH = 1280;
        int HEIGHT = 720;
        int PADDING = 50;

        // window management
        window = new JFrame();
        window.setTitle("Page Replacement");
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setLayout(null);
        window.setSize(WIDTH, HEIGHT);
        window.setLocationRelativeTo(null);

        // TODO
        // input comma separated array of positive ints
        // input number of pages
        // input select algorithm
        // input run button

        // button
        JButton button = new JButton();
        button.setBounds(PADDING, PADDING, 100, 50);
        button.setText("Run");
        window.add(button);

        // output grid
        JPanel outputGridPanel = new JPanel();
        outputGridPanel.setLayout(new GridLayout(3, 100)); // 100 rows, 3 columns
        outputGridPanel.setBounds(PADDING, 400, WIDTH - PADDING * 2, 70); // position + size within main window

        // sample grid content
        for (int i = 1; i <= 100; i++) {
            JLabel cell = new JLabel("" + i);
            cell.setHorizontalAlignment(SwingConstants.CENTER);
            cell.setBorder(BorderFactory.createLineBorder(Color.GRAY));
            outputGridPanel.add(cell);
        }

        window.add(outputGridPanel);
    }

    public void show() {
        window.setVisible(true);
    }
}
