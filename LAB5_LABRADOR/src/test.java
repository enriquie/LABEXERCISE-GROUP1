import javax.swing.*;
import java.awt.event.*;

// Node class for Singly Linked List
class Node {
    String data;
    Node next;
    Node(String data) {
        this.data = data;
        this.next = null;
    }
}

// Singly Linked List class
class SinglyLinkedList {
    Node head;

    // Insert at start
    void insertAtStart(String data) {
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
    }

    // Insert at end
    void insertAtEnd(String data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
    }

    // Delete first occurrence
    boolean delete(String data) {
        if (head == null) return false;

        if (head.data.equals(data)) {
            head = head.next;
            return true;
        }

        Node temp = head;
        while (temp.next != null && !temp.next.data.equals(data)) {
            temp = temp.next;
        }

        if (temp.next == null) return false;

        temp.next = temp.next.next;
        return true;
    }

    // Traverse and return the list as String
    String displayList() {
        if (head == null) return "List is empty.";
        StringBuilder sb = new StringBuilder();
        Node temp = head;
        while (temp != null) {
            sb.append(temp.data).append(" → ");
            temp = temp.next;
        }
        sb.append("null");
        return sb.toString();
    }
}

// Main GUI class
public class test extends JFrame {

    private final JTextField inputField;
    private final JTextArea outputArea;
    private final SinglyLinkedList list;

    public test() {
        setTitle("DATA STRUCTURE LAB #5 - LABRADOR 65037");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        list = new SinglyLinkedList();

        JLabel label = new JLabel("Enter Data:");
        inputField = new JTextField(20);
        JButton insertStartBtn = new JButton("Insert Start");
        JButton insertEndBtn = new JButton("Insert End");
        JButton deleteBtn = new JButton("Delete");
        JButton displayBtn = new JButton("Display List");
        outputArea = new JTextArea(10, 40);
        outputArea.setEditable(false);
        JScrollPane scroll = new JScrollPane(outputArea);

        JPanel panel = new JPanel();
        panel.add(label);
        panel.add(inputField);
        panel.add(insertStartBtn);
        panel.add(insertEndBtn);
        panel.add(deleteBtn);
        panel.add(displayBtn);
        panel.add(scroll);
        add(panel);

        // Button Actions
        insertStartBtn.addActionListener(e -> insertStart());
        insertEndBtn.addActionListener(e -> insertEnd());
        deleteBtn.addActionListener(e -> deleteNode());
        displayBtn.addActionListener(e -> displayList());
    }

    private void insertStart() {
        String data = inputField.getText().trim();
        if (data.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a value.");
            return;
        }
        list.insertAtStart(data);
        inputField.setText("");
        displayList();
    }

    private void insertEnd() {
        String data = inputField.getText().trim();
        if (data.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a value.");
            return;
        }
        list.insertAtEnd(data);
        inputField.setText("");
        displayList();
    }

    private void deleteNode() {
        String data = inputField.getText().trim();
        if (data.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a value to delete.");
            return;
        }
        boolean deleted = list.delete(data);
        JOptionPane.showMessageDialog(this, deleted ? "Node deleted." : "Value not found.");
        inputField.setText("");
        displayList();
    }

    private void displayList() {
        outputArea.setText(list.displayList());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new test().setVisible(true));
    }
}
