import java.awt.*;
import javax.swing.*;

public class ToDoListApp extends JFrame {
    private TaskManager manager;
    private DefaultListModel<String> listModel;
    private JList<String> taskList;
    private JTextField taskField;

    public ToDoListApp() {
        manager = new TaskManager();
        setTitle("ToDo List App");
        setSize(400, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Layout manager
        setLayout(new BorderLayout());

        // Input panel (top)
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new FlowLayout());

        taskField = new JTextField(20);
        JButton addButton = new JButton("Add Task");
        inputPanel.add(taskField);
        inputPanel.add(addButton);

        add(inputPanel, BorderLayout.NORTH);

        // Task list (center)
        listModel = new DefaultListModel<>();
        taskList = new JList<>(listModel);
        JScrollPane scrollPane = new JScrollPane(taskList);
        add(scrollPane, BorderLayout.CENTER);

        // Button panel (bottom)
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout());

        JButton deleteButton = new JButton("Delete Task");
        JButton completeButton = new JButton("Mark Complete");
        buttonPanel.add(deleteButton);
        buttonPanel.add(completeButton);

        add(buttonPanel, BorderLayout.SOUTH);

        // Event Handling
        addButton.addActionListener(e -> {
            String text = taskField.getText().trim();
            if (!text.isEmpty()) {
                manager.addTask(text);
                refreshList();
                taskField.setText("");
            }
        });

        deleteButton.addActionListener(e -> {
            int index = taskList.getSelectedIndex();
            if (index != -1) {
                manager.deleteTask(index);
                refreshList();
            }
        });

        completeButton.addActionListener(e -> {
            int index = taskList.getSelectedIndex();
            if (index != -1) {
                manager.toggleTask(index);
                refreshList();
            }
        });

        refreshList();
    }

    private void refreshList() {
        listModel.clear();
        for (Task task : manager.getTasks()) {
            listModel.addElement(task.toString());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ToDoListApp().setVisible(true);
        });
    }
}
