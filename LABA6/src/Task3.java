import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.util.List;

public class Task3 extends JFrame {
    private DefaultTableModel tableModel;
    private JTable bookTable;
    private TableRowSorter<DefaultTableModel> sorter;
    private JTextField idField, titleField, authorField, yearField, searchField;
    private JCheckBox availableCheck;

    public Task3() {
        setTitle("Облік книг у бібліотеці");
        setSize(750, 480);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        createMenuBar();

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.add(new JLabel("Пошук:"));
        searchField = new JTextField(25);
        JButton searchButton = new JButton("Знайти");
        JButton resetFilterButton = new JButton("Показати всі");
        topPanel.add(searchField);
        topPanel.add(searchButton);
        topPanel.add(resetFilterButton);
        add(topPanel, BorderLayout.NORTH);

        String[] columns = {"ID", "Назва книги", "Автор", "Рік видання", "Наявність"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public Class<?> getColumnClass(int columnIndex) {
                return switch (columnIndex) {
                    case 0, 3 -> Integer.class;
                    case 4 -> Boolean.class;
                    default -> String.class;
                };
            }

            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 4;
            }
        };

        tableModel.addRow(new Object[]{1, "Кобзар", "Тарас Шевченко", 1840, true});
        tableModel.addRow(new Object[]{2, "Тіні забутих предків", "Михайло Коцюбинський", 1911, true});
        tableModel.addRow(new Object[]{3, "Тигролови", "Іван Багряний", 1944, false});

        bookTable = new JTable(tableModel);
        sorter = new TableRowSorter<>(tableModel);
        bookTable.setRowSorter(sorter);
        add(new JScrollPane(bookTable), BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(5, 10, 10, 10));

        JPanel inputPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        idField = new JTextField(4);
        titleField = new JTextField(14);
        authorField = new JTextField(14);
        yearField = new JTextField(5);
        availableCheck = new JCheckBox("В наявності", true);

        inputPanel.add(new JLabel("ID:"));
        inputPanel.add(idField);
        inputPanel.add(new JLabel("Назва:"));
        inputPanel.add(titleField);
        inputPanel.add(new JLabel("Автор:"));
        inputPanel.add(authorField);
        inputPanel.add(new JLabel("Рік:"));
        inputPanel.add(yearField);
        inputPanel.add(availableCheck);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton addButton = new JButton("Додати книгу");
        JButton deleteButton = new JButton("Видалити обрану");
        buttonPanel.add(addButton);
        buttonPanel.add(deleteButton);
        bottomPanel.add(inputPanel);
        bottomPanel.add(buttonPanel);
        add(bottomPanel, BorderLayout.SOUTH);
        addButton.addActionListener(e -> addBook());
        deleteButton.addActionListener(e -> deleteSelectedBook());
        searchButton.addActionListener(e -> filterTable());
        resetFilterButton.addActionListener(e -> {
            searchField.setText("");
            sorter.setRowFilter(null);
        });
    }

    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        JMenu fileMenu = new JMenu("Файл");
        JMenuItem clearAllItem = new JMenuItem("Очистити все");
        clearAllItem.addActionListener(e -> tableModel.setRowCount(0));
        fileMenu.add(clearAllItem);

        JMenu sortMenu = new JMenu("Сортування");
        JMenuItem sortByAuthorItem = new JMenuItem("За автором");
        JMenuItem sortByYearItem = new JMenuItem("За роком");

        sortByAuthorItem.addActionListener(e ->
                sorter.setSortKeys(List.of(new RowSorter.SortKey(2, SortOrder.ASCENDING)))
        );
        sortByYearItem.addActionListener(e ->
                sorter.setSortKeys(List.of(new RowSorter.SortKey(3, SortOrder.ASCENDING)))
        );

        sortMenu.add(sortByAuthorItem);
        sortMenu.add(sortByYearItem);

        menuBar.add(fileMenu);
        menuBar.add(sortMenu);
        setJMenuBar(menuBar);
    }

    private void addBook() {
        try {
            int id = Integer.parseInt(idField.getText().trim());
            String title = titleField.getText().trim();
            String author = authorField.getText().trim();
            int year = Integer.parseInt(yearField.getText().trim());
            boolean available = availableCheck.isSelected();

            if (title.isEmpty() || author.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Заповніть назву та автора!", "Помилка", JOptionPane.WARNING_MESSAGE);
                return;
            }

            tableModel.addRow(new Object[]{id, title, author, year, available});
            idField.setText("");
            titleField.setText("");
            authorField.setText("");
            yearField.setText("");
            availableCheck.setSelected(true);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ID та Рік мають бути цілими числами!", "Помилка", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteSelectedBook() {
        int selectedRow = bookTable.getSelectedRow();
        if (selectedRow >= 0) {
            int modelRow = bookTable.convertRowIndexToModel(selectedRow);
            tableModel.removeRow(modelRow);
        } else {
            JOptionPane.showMessageDialog(this, "Оберіть рядок для видалення!", "Увага", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void filterTable() {
        String query = searchField.getText().trim();
        if (query.isEmpty()) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(RowFilter.regexFilter("(?i)" + query));
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Task3().setVisible(true));
    }
}