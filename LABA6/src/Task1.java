import javax.swing.*;
import java.awt.*;

public class Task1 extends JFrame {
    private JTextField inputField;
    private JComboBox<String> conversionBox;
    private JLabel resultLabel;

    public Task1() {
        setTitle("Конвертер довжин та мас");
        setSize(420, 230);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new GridLayout(4, 2, 10, 12));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        inputField = new JTextField();
        String[] conversions = {
                "Кілометри -> Милі",
                "Милі -> Кілометри",
                "Кілограми -> Фунти",
                "Фунти -> Кілограми"
        };
        conversionBox = new JComboBox<>(conversions);
        JButton convertButton = new JButton("Перевести");
        resultLabel = new JLabel("0.00");
        resultLabel.setFont(new Font("Arial", Font.BOLD, 14));

        mainPanel.add(new JLabel("Введіть значення:"));
        mainPanel.add(inputField);
        mainPanel.add(new JLabel("Напрямок конвертації:"));
        mainPanel.add(conversionBox);
        mainPanel.add(new JLabel());
        mainPanel.add(convertButton);
        mainPanel.add(new JLabel("Результат:"));
        mainPanel.add(resultLabel);

        add(mainPanel);

        convertButton.addActionListener(e -> performConversion());
        inputField.addActionListener(e -> performConversion());
    }

    private void performConversion() {
        String text = inputField.getText().trim().replace(',', '.');
        try {
            double value = Double.parseDouble(text);
            if (value < 0) {
                JOptionPane.showMessageDialog(this, "Значення не може бути від'ємним!", "Помилка", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int index = conversionBox.getSelectedIndex();
            double result = switch (index) {
                case 0 -> value * 0.621371;
                case 1 -> value / 0.621371;
                case 2 -> value * 2.20462;
                case 3 -> value / 2.20462;
                default -> 0;
            };

            resultLabel.setText(String.format("%.4f", result));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Введіть коректне числове значення!", "Помилка", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Task1().setVisible(true));
    }
}