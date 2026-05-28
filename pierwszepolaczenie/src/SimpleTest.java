import javax.swing.*;

public class SimpleTest extends JFrame {

    private JPanel mainPanel;
    private JLabel myLabel;
    private JButton actionButton;

    public SimpleTest() {
        setContentPane(mainPanel);
        setTitle("Pierwsze Połączenie");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(300, 200);
        setLocationRelativeTo(null);
        setVisible(true);

        actionButton.addActionListener(e -> myLabel.setText("Witaj w Swing!"));
    }

    public static void main(String[] args) {
        new SimpleTest();
    }
}