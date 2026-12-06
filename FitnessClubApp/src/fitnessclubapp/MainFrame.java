/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fitnessclubapp;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

// MainFrame is the main window of the application.
// It builds the screen and reacts when staff click the buttons.
public class MainFrame extends JFrame {

    // Stores all the members added during this session
    private MemberManager memberManager = new MemberManager();

    // Input components
    private JTextField idField = new JTextField(15);
    private JTextField nameField = new JTextField(15);
    private JTextField ageField = new JTextField(15);
    private JComboBox<String> typeBox =
            new JComboBox<>(new String[]{"Basic", "Standard", "Premium"});
    private JTextField durationField = new JTextField(15);

    // Output components
    private JTextArea feeArea = new JTextArea(6, 40);
    private DefaultTableModel tableModel;
    private JTable memberTable;

    // Constructor: builds the window when it is created
    public MainFrame() {
        setTitle("Fitness Club Membership Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Input panel at the top, fee box and table below it
        add(createInputPanel(), BorderLayout.NORTH);

        JPanel lowerPanel = new JPanel(new BorderLayout(10, 10));
        lowerPanel.add(createFeePanel(), BorderLayout.NORTH);
        lowerPanel.add(createTablePanel(), BorderLayout.CENTER);
        add(lowerPanel, BorderLayout.CENTER);

        pack();                       // size the window to fit its contents
        setLocationRelativeTo(null);  // centre it on the screen
    }

    // ---------- Building the screen ----------

    // Labels, input fields and the three buttons
    private JPanel createInputPanel() {
        JPanel fieldsPanel = new JPanel(new GridLayout(5, 2, 8, 8));
        fieldsPanel.add(new JLabel("Member ID:"));
        fieldsPanel.add(idField);
        fieldsPanel.add(new JLabel("Name:"));
        fieldsPanel.add(nameField);
        fieldsPanel.add(new JLabel("Age:"));
        fieldsPanel.add(ageField);
        fieldsPanel.add(new JLabel("Membership type:"));
        fieldsPanel.add(typeBox);
        fieldsPanel.add(new JLabel("Duration (months):"));
        fieldsPanel.add(durationField);

        JButton addButton = new JButton("Add Member");
        JButton deleteButton = new JButton("Delete Member");
        JButton clearButton = new JButton("Clear");

        // Event handling: each button runs its own method when clicked
        addButton.addActionListener(e -> handleAddMember());
        deleteButton.addActionListener(e -> handleDeleteMember());
        clearButton.addActionListener(e -> clearFields());

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttonPanel.add(addButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);

        JPanel inputPanel = new JPanel(new BorderLayout(8, 8));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Member details"));
        inputPanel.add(fieldsPanel, BorderLayout.CENTER);
        inputPanel.add(buttonPanel, BorderLayout.SOUTH);
        return inputPanel;
    }

    // Read-only text area that shows the fee breakdown
    private JPanel createFeePanel() {
        feeArea.setEditable(false);

        JPanel feePanel = new JPanel(new BorderLayout());
        feePanel.setBorder(BorderFactory.createTitledBorder("Fee breakdown"));
        feePanel.add(new JScrollPane(feeArea), BorderLayout.CENTER);
        return feePanel;
    }

    // Table listing every member
    private JPanel createTablePanel() {
        String[] columns = {"ID", "Name", "Age", "Type", "Months", "Total Fee"};

        // Override isCellEditable so staff can't type into the table cells
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        memberTable = new JTable(tableModel);

        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createTitledBorder("Member list"));
        tablePanel.add(new JScrollPane(memberTable), BorderLayout.CENTER);
        return tablePanel;
    }

    // ---------- Button actions ----------

    // Runs when "Add Member" is clicked
    private void handleAddMember() {
        // Read what staff typed
        String memberId = idField.getText().trim();
        String name = nameField.getText().trim();
        String ageText = ageField.getText().trim();
        String durationText = durationField.getText().trim();
        String type = (String) typeBox.getSelectedItem();

        // Check the input first. If there is an error, show it and stop.
String error = MemberValidator.validate(memberId, name, ageText,
        durationText, memberManager.getMembers());
if (!error.isEmpty()) {
    JOptionPane.showMessageDialog(this, error,
            "Invalid input", JOptionPane.ERROR_MESSAGE);
    return; // stop here so no member is created
}

        // Convert the text into numbers
        int age = Integer.parseInt(ageText);
        int months = Integer.parseInt(durationText);

        // Work out the fee using the FeeCalculator
        double subtotal = FeeCalculator.calculateSubtotal(type, months);
        double discount = FeeCalculator.calculateDiscount(type, months);
        double total = FeeCalculator.calculateTotal(type, months);

        // Create the member, store it, and update the screen
        Member member = new Member(memberId, name, age, type, months, total);
        memberManager.addMember(member);
        refreshTable();
        showFeeBreakdown(member, subtotal, discount);
        clearFields();
    }

    // Runs when "Delete Member" is clicked
    private void handleDeleteMember() {
        int selectedRow = memberTable.getSelectedRow(); // -1 means nothing selected

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a member to delete.",
                    "No member selected", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Ask before deleting, because it can't be undone
        int answer = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete this member?",
                "Confirm delete", JOptionPane.YES_NO_OPTION);

        if (answer == JOptionPane.YES_OPTION) {
            String memberId = (String) tableModel.getValueAt(selectedRow, 0);
            memberManager.deleteMember(memberId);
            refreshTable();
            feeArea.setText("Member " + memberId + " was deleted.");
        }
    }

    // Empties the input fields (the Clear button and Add both use this)
    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        ageField.setText("");
        durationField.setText("");
        typeBox.setSelectedIndex(0);
    }

    // ---------- Helper methods that update the screen ----------

    // Rebuilds the table from the current list of members
    private void refreshTable() {
        tableModel.setRowCount(0); // remove all existing rows
        for (Member member : memberManager.getMembers()) {
            tableModel.addRow(new Object[]{
                member.getMemberId(),
                member.getName(),
                member.getAge(),
                member.getMembershipType(),
                member.getDurationMonths(),
                String.format("$%.2f", member.getTotalFee())
            });
        }
    }

    // Shows the fee details of the member that was just added
    private void showFeeBreakdown(Member member, double subtotal, double discount) {
        feeArea.setText(String.format(
                "Member: %s (%s)%n"
                + "Membership: %s%n"
                + "Duration: %d months%n"
                + "Subtotal: $%.2f%n"
                + "Discount: -$%.2f%n"
                + "Total fee: $%.2f",
                member.getName(), member.getMemberId(),
                member.getMembershipType(),
                member.getDurationMonths(),
                subtotal, discount, member.getTotalFee()));
    }
}