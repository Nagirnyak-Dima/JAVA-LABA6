import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class Task2 extends JFrame {
    private JRadioButton smallRadio, mediumRadio, largeRadio;
    private JCheckBox cheeseCheck, mushroomsCheck, sauceCheck;
    private JTextField addressField;
    private JLabel priceLabel;

    public Task2() {
        setTitle("Замовлення піци");
        setSize(450, 360);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel centerPanel = new JPanel(new GridLayout(3, 1, 10, 10));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        JPanel sizePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        sizePanel.setBorder(BorderFactory.createTitledBorder("Розмір піци"));
        smallRadio = new JRadioButton("Мала (150 грн)", true);
        mediumRadio = new JRadioButton("Середня (220 грн)");
        largeRadio = new JRadioButton("Велика (290 грн)");
        ButtonGroup sizeGroup = new ButtonGroup();
        sizeGroup.add(smallRadio);
        sizeGroup.add(mediumRadio);
        sizeGroup.add(largeRadio);
        sizePanel.add(smallRadio);
        sizePanel.add(mediumRadio);
        sizePanel.add(largeRadio);

        JPanel extrasPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        extrasPanel.setBorder(BorderFactory.createTitledBorder("Додаткові інгредієнти"));
        cheeseCheck = new JCheckBox("Сир (+35 грн)");
        mushroomsCheck = new JCheckBox("Гриби (+30 грн)");
        sauceCheck = new JCheckBox("Соус (+20 грн)");
        extrasPanel.add(cheeseCheck);
        extrasPanel.add(mushroomsCheck);
        extrasPanel.add(sauceCheck);

        JPanel addressPanel = new JPanel(new BorderLayout(5, 5));
        addressPanel.setBorder(BorderFactory.createTitledBorder("Адреса доставки"));
        addressField = new JTextField();
        addressPanel.add(addressField, BorderLayout.CENTER);

        centerPanel.add(sizePanel);
        centerPanel.add(extrasPanel);
        centerPanel.add(addressPanel);

        JPanel bottomPanel = new JPanel(new GridBagLayout());
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(5, 15, 15, 15));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        priceLabel = new JLabel("Вартість: 150 грн");
        priceLabel.setFont(new Font("Arial", Font.BOLD, 15));
        JButton orderButton = new JButton("Оформити");
        JButton resetButton = new JButton("Скинути");

        gbc.gridx = 0; gbc.weightx = 1.0; gbc.anchor = GridBagConstraints.WEST;
        bottomPanel.add(priceLabel, gbc);
        gbc.gridx = 1; gbc.weightx = 0; gbc.anchor = GridBagConstraints.EAST;
        bottomPanel.add(resetButton, gbc);
        gbc.gridx = 2;
        bottomPanel.add(orderButton, gbc);

        add(centerPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        ActionListener updatePriceListener = e -> calculateTotal();
        smallRadio.addActionListener(updatePriceListener);
        mediumRadio.addActionListener(updatePriceListener);
        largeRadio.addActionListener(updatePriceListener);
        cheeseCheck.addActionListener(updatePriceListener);
        mushroomsCheck.addActionListener(updatePriceListener);
        sauceCheck.addActionListener(updatePriceListener);

        resetButton.addActionListener(e -> resetForm());
        orderButton.addActionListener(e -> showReceiptDialog());
    }

    private int calculateTotal() {
        int total = 0;
        if (smallRadio.isSelected()) total += 150;
        else if (mediumRadio.isSelected()) total += 220;
        else if (largeRadio.isSelected()) total += 290;

        if (cheeseCheck.isSelected()) total += 35;
        if (mushroomsCheck.isSelected()) total += 30;
        if (sauceCheck.isSelected()) total += 20;

        priceLabel.setText("Вартість: " + total + " грн");
        return total;
    }

    private void resetForm() {
        smallRadio.setSelected(true);
        cheeseCheck.setSelected(false);
        mushroomsCheck.setSelected(false);
        sauceCheck.setSelected(false);
        addressField.setText("");
        calculateTotal();
    }

    private void showReceiptDialog() {
        String address = addressField.getText().trim();
        if (address.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Вкажіть адресу доставки!", "Помилка", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String size = smallRadio.isSelected() ? "Мала" : mediumRadio.isSelected() ? "Середня" : "Велика";
        StringBuilder extras = new StringBuilder();
        if (cheeseCheck.isSelected()) extras.append("Сир, ");
        if (mushroomsCheck.isSelected()) extras.append("Гриби, ");
        if (sauceCheck.isSelected()) extras.append("Соус, ");
        String extrasStr = extras.length() > 0 ? extras.substring(0, extras.length() - 2) : "Без добавок";

        JDialog receiptDialog = new JDialog(this, "Чек замовлення", true);
        receiptDialog.setSize(320, 240);
        receiptDialog.setLocationRelativeTo(this);
        receiptDialog.setLayout(new BorderLayout(10, 10));

        JTextArea receiptArea = new JTextArea();
        receiptArea.setEditable(false);
        receiptArea.setMargin(new Insets(10, 10, 10, 10));
        receiptArea.setText(
                "=== ВАШЕ ЗАМОВЛЕННЯ ===\n\n" +
                        "Розмір піци: " + size + "\n" +
                        "Добавки: " + extrasStr + "\n" +
                        "Адреса: " + address + "\n" +
                        "-----------------------\n" +
                        "До сплати: " + calculateTotal() + " грн"
        );

        JButton closeButton = new JButton("ОК");
        closeButton.addActionListener(e -> receiptDialog.dispose());

        receiptDialog.add(new JScrollPane(receiptArea), BorderLayout.CENTER);
        receiptDialog.add(closeButton, BorderLayout.SOUTH);
        receiptDialog.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Task2().setVisible(true));
    }
}