import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;

class Task {
    String name;
    String deadline;
    boolean completed;

    public Task(String name, String deadline) {
        this.name = name;
        this.deadline = deadline;
        this.completed = false;
    }

    public String toString() {
        return (completed ? "✔ " : "❌ ") + name + " [Due: " + deadline + "]";
    }
}

class TaskCellRenderer extends JPanel implements ListCellRenderer<Task> {
    private JLabel statusLabel = new JLabel();
    private JLabel nameLabel = new JLabel();
    private JLabel deadlineLabel = new JLabel();
    private static final Color COMPLETED_BG = new Color(220, 240, 220);
    private static final Color INCOMPLETE_BG = new Color(255, 250, 240);
    private static final Color COMPLETED_FG = new Color(80, 180, 80);
    private static final Color INCOMPLETE_FG = new Color(200, 80, 80);
    private static final Color TEXT_COLOR = new Color(40, 40, 40);
    private static final Color DEADLINE_COLOR = new Color(100, 100, 100);

    public TaskCellRenderer() {
        setLayout(new BorderLayout(10, 0));
        setBorder(new EmptyBorder(8, 12, 8, 12));

        statusLabel.setFont(new Font("Arial", Font.BOLD, 20));
        statusLabel.setPreferredSize(new Dimension(40, 40));
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);

        JPanel centerPanel = new JPanel(new GridLayout(2, 1, 0, 3));
        nameLabel.setFont(new Font("Arial", Font.PLAIN, 15));
        nameLabel.setForeground(TEXT_COLOR);

        deadlineLabel.setFont(new Font("Arial", Font.ITALIC, 12));
        deadlineLabel.setForeground(DEADLINE_COLOR);

        centerPanel.setOpaque(false);
        centerPanel.add(nameLabel);
        centerPanel.add(deadlineLabel);

        add(statusLabel, BorderLayout.WEST);
        add(centerPanel, BorderLayout.CENTER);
    }

    @Override
    public Component getListCellRendererComponent(JList<? extends Task> list, Task task,
int index, boolean isSelected, boolean cellHasFocus) {
        if (task.completed) {
            setBackground(COMPLETED_BG);
            statusLabel.setText("✓");
            statusLabel.setForeground(COMPLETED_FG);
            nameLabel.setText("<html><s>" + task.name + "</s></html>");
        } else {
            setBackground(INCOMPLETE_BG);
            statusLabel.setText("●");
            statusLabel.setForeground(INCOMPLETE_FG);
            nameLabel.setText(task.name);
        }

        deadlineLabel.setText("📅 Due: " + task.deadline);

        setOpaque(true);
        if (isSelected) {
            setBackground(new Color(200, 220, 255));
            setBorder(BorderFactory.createLineBorder(new Color(100, 150, 255), 2));
        } else {
            setBorder(new EmptyBorder(8, 12, 8, 12));
        }

        return this;
    }
}

public class TodoWithDeadline {

    DefaultListModel<Task> model = new DefaultListModel<>();
    JList<Task> taskList = new JList<>(model);

    public TodoWithDeadline() {
        JFrame frame = new JFrame("📋 To-Do App (Deadline Version)");
        frame.setSize(600, 700);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout(10,10));
        frame.getContentPane().setBackground(new Color(250, 250, 250));

        JPanel topPanel = new JPanel(new GridLayout(2,1,8,8));
        topPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        topPanel.setBackground(new Color(245, 245, 250));

        JPanel inputPanel = new JPanel(new BorderLayout(10,10));
        inputPanel.setBackground(new Color(245, 245, 250));
        inputPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 220), 1),
            new EmptyBorder(12, 12, 12, 12)
        ));
        
        JLabel taskLabel = new JLabel("📝 Task:");
        taskLabel.setFont(new Font("Arial", Font.BOLD, 13));
        taskLabel.setForeground(new Color(50, 50, 50));
        
        JTextField taskField = new JTextField();
        taskField.setFont(new Font("Arial", Font.PLAIN, 14));
        taskField.setBorder(BorderFactory.createLineBorder(new Color(180, 180, 200), 1));
        
        inputPanel.add(taskLabel, BorderLayout.WEST);
        inputPanel.add(taskField, BorderLayout.CENTER);

        JPanel timePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        timePanel.setBackground(new Color(245, 245, 250));
        timePanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 220), 1),
            new EmptyBorder(12, 12, 12, 12)
        ));

        JLabel deadlineLabel = new JLabel("📅 Deadline:");
        deadlineLabel.setFont(new Font("Arial", Font.BOLD, 13));
        deadlineLabel.setForeground(new Color(50, 50, 50));

        SpinnerDateModel dateModel = new SpinnerDateModel();
        JSpinner dateSpinner = new JSpinner(dateModel);
        dateSpinner.setFont(new Font("Arial", Font.PLAIN, 13));

        JSpinner.DateEditor dateEditor = new JSpinner.DateEditor(dateSpinner, "dd-MM-yyyy HH:mm");
        dateEditor.getTextField().setFont(new Font("Arial", Font.PLAIN, 12));
        dateEditor.getTextField().setBorder(BorderFactory.createLineBorder(new Color(180, 180, 200), 1));
        dateSpinner.setEditor(dateEditor);

        JButton addBtn = new JButton("✨ Add Task");
        addBtn.setFont(new Font("Arial", Font.BOLD, 13));
        addBtn.setBackground(new Color(70, 130, 220));
        addBtn.setForeground(Color.WHITE);
        addBtn.setFocusPainted(false);
        addBtn.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
        addBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        timePanel.add(deadlineLabel);
        timePanel.add(dateSpinner);
        timePanel.add(addBtn);

        topPanel.add(inputPanel);
        topPanel.add(timePanel);

        frame.add(topPanel, BorderLayout.NORTH);

        taskList.setFont(new Font("Arial", Font.PLAIN, 16));
        taskList.setCellRenderer(new TaskCellRenderer());
        taskList.setFixedCellHeight(70);
        taskList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        frame.add(new JScrollPane(taskList), BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 12));
        bottomPanel.setBackground(new Color(245, 245, 250));
        bottomPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        JButton completeBtn = new JButton("✅ Toggle Complete");
        completeBtn.setFont(new Font("Arial", Font.BOLD, 12));
        completeBtn.setBackground(new Color(100, 180, 80));
        completeBtn.setForeground(Color.WHITE);
        completeBtn.setFocusPainted(false);
        completeBtn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        completeBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JButton deleteBtn = new JButton("🗑️ Delete Task");
        deleteBtn.setFont(new Font("Arial", Font.BOLD, 12));
        deleteBtn.setBackground(new Color(220, 80, 80));
        deleteBtn.setForeground(Color.WHITE);
        deleteBtn.setFocusPainted(false);
        deleteBtn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        deleteBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        bottomPanel.add(completeBtn);
        bottomPanel.add(deleteBtn);

        frame.add(bottomPanel, BorderLayout.SOUTH);

        addBtn.addActionListener(e -> {
            String taskText = taskField.getText();
            Date selectedDate = (Date) dateSpinner.getValue();

            if (taskText.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Enter task!");
                return;
            }

            String deadline = new SimpleDateFormat("dd-MM-yyyy HH:mm").format(selectedDate);

            model.addElement(new Task(taskText, deadline));
            taskField.setText("");
        });

        completeBtn.addActionListener(e -> {
            int index = taskList.getSelectedIndex();
            if (index != -1) {
                Task task = model.get(index);
                task.completed = !task.completed;
                taskList.repaint();
            }
        });

        deleteBtn.addActionListener(e -> {
            int index = taskList.getSelectedIndex();
            if (index != -1) {
                model.remove(index);
            }
        });

        frame.setVisible(true);
    }

    public static void main(String[] args) {
        new TodoWithDeadline();
    }
}