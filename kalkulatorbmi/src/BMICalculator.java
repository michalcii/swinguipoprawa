import javax.swing.*;
import java.awt.*;

public class BMICalculator extends JFrame {

    private JPanel mainPanel;
    private JTextField weightField;
    private JTextField heightField;
    private JButton obliczBMIButton;
    private JLabel resultLabel;

    public BMICalculator() {
        setContentPane(mainPanel);
        setTitle("Kalkulator BMI");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 280);
        setLocationRelativeTo(null);
        setResizable(false);

        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        obliczBMIButton.addActionListener(e -> obliczBMI());
    }

    private void obliczBMI() {
        try {
            String wagaText = weightField.getText().trim().replace(",", ".");
            String wzrostText = heightField.getText().trim().replace(",", ".");

            double waga = Double.parseDouble(wagaText);
            double wzrostCm = Double.parseDouble(wzrostText);

            if (waga <= 0 || wzrostCm <= 0) {
                throw new NumberFormatException();
            }

            double wzrostM = wzrostCm / 100.0;
            double bmi = waga / (wzrostM * wzrostM);

            String kategoria;
            Color kolor;

            if (bmi < 18.5) {
                kategoria = "Niedowaga";
                kolor = new Color(255, 140, 0);
            } else if (bmi < 25.0) {
                kategoria = "Waga prawidłowa";
                kolor = new Color(0, 180, 0);
            } else if (bmi < 30.0) {
                kategoria = "Nadwaga";
                kolor = new Color(255, 140, 0);
            } else {
                kategoria = "Otyłość";
                kolor = Color.RED;
            }

            resultLabel.setText(String.format("BMI: %.2f — %s", bmi, kategoria));
            resultLabel.setForeground(kolor);

        } catch (Exception ex) {
            resultLabel.setText("Błąd: Wpisz poprawne liczby dodatnie!");
            resultLabel.setForeground(Color.RED);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BMICalculator().setVisible(true));
    }
}