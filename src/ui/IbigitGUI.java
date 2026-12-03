package ui;

import core.Repository;
import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.OutputStream;
import java.io.PrintStream;

public class IbigitGUI extends JFrame {
    private Repository repo = new Repository();
    private JTextArea outputArea = new JTextArea();

    public IbigitGUI() {
        setTitle("Ibigit - Mini Version Control System");
        setSize(750, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // 1. Center: Dark-Mode Output Console
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        outputArea.setBackground(new Color(30, 30, 30));
        outputArea.setForeground(new Color(0, 255, 128));
        outputArea.setMargin(new Insets(10, 10, 10, 10));
        add(new JScrollPane(outputArea), BorderLayout.CENTER);

        // Redirect System.out.println() into the GUI console
        redirectSystemOut();

        // 2. Left Sidebar: Command Buttons
        JPanel buttonPanel = new JPanel(new GridLayout(8, 1, 8, 8));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 0));

        JButton initBtn = new JButton("1. Init Repo");
        JButton addBtn = new JButton("2. Add File");
        JButton commitBtn = new JButton("3. Commit");
        JButton branchBtn = new JButton("4. Create Branch");
        JButton checkoutBtn = new JButton("5. Checkout Branch");
        JButton mergeBtn = new JButton("6. Merge Branch");
        JButton logBtn = new JButton("7. View Log");
        JButton clearBtn = new JButton("Clear Console");

        buttonPanel.add(initBtn);
        buttonPanel.add(addBtn);
        buttonPanel.add(commitBtn);
        buttonPanel.add(branchBtn);
        buttonPanel.add(checkoutBtn);
        buttonPanel.add(mergeBtn);
        buttonPanel.add(logBtn);
        buttonPanel.add(clearBtn);

        add(buttonPanel, BorderLayout.WEST);

        // 3. Wire Buttons to Repository Commands
        initBtn.addActionListener(e -> repo.init());

        addBtn.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser(new File("."));
            if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                try {
                    repo.add(chooser.getSelectedFile().getAbsolutePath());
                } catch (Exception ex) {
                    System.out.println("Error adding file: " + ex.getMessage());
                }
            }
        });

        commitBtn.addActionListener(e -> {
            String msg = JOptionPane.showInputDialog(this, "Enter commit message:");
            if (msg != null && !msg.trim().isEmpty()) {
                try {
                    repo.commit(msg.trim());
                } catch (Exception ex) {
                    System.out.println("Error committing: " + ex.getMessage());
                }
            }
        });

        branchBtn.addActionListener(e -> {
            String name = JOptionPane.showInputDialog(this, "Enter new branch name:");
            if (name != null && !name.trim().isEmpty()) {
                repo.branch(name.trim());
            }
        });

        checkoutBtn.addActionListener(e -> {
            String name = JOptionPane.showInputDialog(this, "Enter branch name to switch to:");
            if (name != null && !name.trim().isEmpty()) {
                repo.checkout(name.trim());
            }
        });

        mergeBtn.addActionListener(e -> {
            String other = JOptionPane.showInputDialog(this, "Enter branch name to merge into current branch:");
            if (other != null && !other.trim().isEmpty()) {
                try {
                    repo.merge(other.trim());
                } catch (Exception ex) {
                    System.out.println("Error merging: " + ex.getMessage());
                }
            }
        });

        logBtn.addActionListener(e -> {
            System.out.println("\n--- Commit History ---");
            repo.log();
        });

        clearBtn.addActionListener(e -> outputArea.setText(""));

        setLocationRelativeTo(null);
        setVisible(true);
        System.out.println("Welcome to Ibigit! Click '1. Init Repo' to begin.");
    }

    private void redirectSystemOut() {
        OutputStream out = new OutputStream() {
            @Override
            public void write(int b) {
                outputArea.append(String.valueOf((char) b));
                outputArea.setCaretPosition(outputArea.getDocument().getLength());
            }
        };
        System.setOut(new PrintStream(out, true));
    }
}