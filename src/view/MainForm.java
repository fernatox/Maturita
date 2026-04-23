package view;

import javax.swing.*;
import java.awt.*;

public class MainForm extends JFrame {
    private JPanel MainPanel;
    private JLabel loadLabel;
    private JButton loadButton;

    public MainForm() {
        init();
    }

    public void init() {
        setTitle("Le tit");
        setSize(new Dimension(400, 400));
        setContentPane(MainPanel);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
        setResizable(false);
    }
}
