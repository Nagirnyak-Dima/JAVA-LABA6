import javax.swing.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n МЕНЮ ");
            System.out.println("1. Завдання 1 Конвертер");
            System.out.println("2. Завдання 2 Форма замовлення піци");
            System.out.println("3. Завдання 3 Облік книг");
            System.out.println("4. Завдання 4 Гра Вгадай число");
            System.out.println("5. Завдання 5 Відскок кола");
            System.out.println("0. Вихід");
            System.out.print("Оберіть пункт: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> SwingUtilities.invokeLater(() -> {
                    Task1 app = new Task1();
                    app.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                    app.setVisible(true);
                });
                case "2" -> SwingUtilities.invokeLater(() -> {
                    Task2 app = new Task2();
                    app.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                    app.setVisible(true);
                });
                case "3" -> SwingUtilities.invokeLater(() -> {
                    Task3 app = new Task3();
                    app.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                    app.setVisible(true);
                });
                case "4" -> SwingUtilities.invokeLater(() -> {
                    Task4 app = new Task4();
                    app.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                    app.setVisible(true);
                });
                case "5" -> SwingUtilities.invokeLater(() -> {
                    Task5 app = new Task5();
                    app.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                    app.setVisible(true);
                });
                case "0" -> {
                    System.out.println("Вихід.");
                    return;
                }
                default -> System.out.println("Невірний вибір.");
            }
        }
    }
}