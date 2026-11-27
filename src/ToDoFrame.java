import javax.swing.*;
import java.awt.*;

public class ToDoFrame extends JFrame {

    private final TaskService service;
    private final JTextField titleField = new JTextField();
    private final DefaultListModel<Task> listModel = new DefaultListModel<>();

    private final JList<Task> taskJList = new JList<>(listModel);

    public ToDoFrame(TaskStorage storage){
        super ("МОИ ЗАДАЧИ");
        this.service = new TaskService(storage);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(520, 380);
        setLocationRelativeTo(null); //центрует окно на экране

        taskJList.setSelectionMode (ListSelectionModel.SINGLE_SELECTION);

        JPanel content = new JPanel(new BorderLayout(10,10));

        content.setBorder(BorderFactory.createEmptyBorder(12,12,12,12));

        content.add(titleField, BorderLayout.NORTH);

        content.add(new JScrollPane(taskJList), BorderLayout.CENTER);

        JButton addButton = new JButton("Добавить");
        JButton completeButton = new JButton("Выполнено");
        JButton deleteButton = new JButton("Удалить");

        JPanel buttons = new JPanel(new FlowLayout());

        buttons.add(addButton);
        buttons.add(completeButton);
        buttons.add(deleteButton);
        content.add(buttons, BorderLayout.SOUTH);

        setContentPane(content);

        addButton.addActionListener(event -> handleAdd()); // связывает нажатие кнопки с нашим методом
        titleField.addActionListener(event -> handleAdd()); // добавляет задачу когда пользователь работает в поле ввода

        completeButton.addActionListener(event -> handleComplete());
        deleteButton.addActionListener(event -> handleDeleteTask());

        refreshList();

    }

    private void refreshList(){
        listModel.clear();
        for (Task task : service.getTasks()){
            listModel.addElement(task);
        }
    }

    private void handleAdd (){
        try {
            Task task = service.addTask(titleField.getText());
            refreshList();

            taskJList.setSelectedValue(task, true);

            titleField.setText("");
            titleField.requestFocusInWindow();
        } catch (IllegalArgumentException e){
            JOptionPane.showMessageDialog(this, e.getMessage(), "Ошибка ввода", JOptionPane.WARNING_MESSAGE);
        }
    }
    // дейстыия при выполнении задачи
    private void handleComplete (){
        Task task = taskJList.getSelectedValue();
        if (task == null){
            JOptionPane.showMessageDialog(this, "Выбери задачку, братан");
            return;
        }
        service.completeTask(task);
        refreshList();
        taskJList.setSelectedValue(task,true);
    }

    //действие при удалении задач
    private void handleDeleteTask(){
        Task task = taskJList.getSelectedValue();
        if (task == null){
            JOptionPane.showMessageDialog(this, "Выбери задачку, братан");
            return;
        }
        service.deleteTask(task);
        refreshList();
    }

}