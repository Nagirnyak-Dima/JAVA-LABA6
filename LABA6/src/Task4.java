import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class Task4 extends JFrame {
    private final Random random = new Random();
    private final DefaultListModel<String> historyModel = new DefaultListModel<>();

    private int secretNumber;
    private int attempts;
    private boolean gameOver;

    private JTextField guessField;
    private JButton guessButton;
    private JButton restartButton;
    private JLabel hintLabel;
    private JLabel attemptsLabel;

    public Task4() {
        setTitle("Гра «Вгадай число»");
        setSize(440, 380);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel topPanel = new JPanel(new BorderLayout(8, 8));
        topPanel.setBorder(BorderFactory.createEmptyBorder(12, 12, 4, 12));

        JPanel inputRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        inputRow.add(new JLabel("Число (1–100):"));
        guessField = new JTextField(8);
        guessButton = new JButton("Перевірити");
        restartButton = new JButton("Нова гра");
        inputRow.add(guessField);
        inputRow.add(guessButton);
        inputRow.add(restartButton);

        JPanel statusRow = new JPanel(new BorderLayout());
        hintLabel = new JLabel("Введіть число та натисніть «Перевірити»");
        hintLabel.setFont(new Font("Arial", Font.BOLD, 13));
        attemptsLabel = new JLabel("Спроб: 0");
        statusRow.add(hintLabel, BorderLayout.WEST);
        statusRow.add(attemptsLabel, BorderLayout.EAST);

        topPanel.add(inputRow, BorderLayout.NORTH);
        topPanel.add(statusRow, BorderLayout.SOUTH);
        add(topPanel, BorderLayout.NORTH);

        JList<String> historyList = new JList<>(historyModel);
        JScrollPane scrollPane = new JScrollPane(historyList);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Історія спроб"));
        add(scrollPane, BorderLayout.CENTER);

        guessButton.addActionListener(e -> checkGuess());
        guessField.addActionListener(e -> checkGuess());
        restartButton.addActionListener(e -> startNewGame());

        startNewGame();
    }

    private void startNewGame() {
        secretNumber = random.nextInt(100) + 1;
        attempts = 0;
        gameOver = false;
        historyModel.clear();
        guessField.setText("");
        guessField.setEnabled(true);
        guessButton.setEnabled(true);
        hintLabel.setText("Загадано число від 1 до 100");
        attemptsLabel.setText("Спроб: 0");
        guessField.requestFocusInWindow();
    }

    private void checkGuess() {
        if (gameOver) {
            return;
        }

        String rawText = guessField.getText().trim();
        int guess;
        try {
            guess = Integer.parseInt(rawText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Введіть ціле число від 1 до 100!", "Помилка", JOptionPane.WARNING_MESSAGE);
            guessField.selectAll();
            guessField.requestFocusInWindow();
            return;
        }

        if (guess < 1 || guess > 100) {
            JOptionPane.showMessageDialog(this, "Число має бути в межах від 1 до 100!", "Помилка", JOptionPane.WARNING_MESSAGE);
            guessField.selectAll();
            guessField.requestFocusInWindow();
            return;
        }

        attempts++;
        attemptsLabel.setText("Спроб: " + attempts);
        guessField.setText("");

        if (guess < secretNumber) {
            hintLabel.setText("Підказка: Більше");
            historyModel.addElement("#" + attempts + ": " + guess + " -> Більше");
        } else if (guess > secretNumber) {
            hintLabel.setText("Підказка: Менше");
            historyModel.addElement("#" + attempts + ": " + guess + " -> Менше");
        } else {
            hintLabel.setText("Вітаю! Вгадали число " + secretNumber + "!");
            historyModel.addElement("#" + attempts + ": " + guess + " -> Вгадано!");
            gameOver = true;
            guessField.setEnabled(false);
            guessButton.setEnabled(false);
            JOptionPane.showMessageDialog(
                    this,
                    "Ви вгадали число " + secretNumber + " за " + attempts + " спроб!",
                    "Перемога",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }

        guessField.requestFocusInWindow();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Task4().setVisible(true));
    }
}