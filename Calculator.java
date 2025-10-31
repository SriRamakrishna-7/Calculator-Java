import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Calculator extends JFrame implements ActionListener {
    private JTextField display;
    private StringBuilder currentInput;
    private double num1, num2, result;
    private char operator;
    private boolean isOperatorPressed;

    public Calculator() {
        // Initialize components
        currentInput = new StringBuilder();
        isOperatorPressed = false;

        // Frame setup
        setTitle("Java Calculator - Portfolio Edition");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(320, 450);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(new Color(30, 30, 30));

        // Display field
        display = new JTextField("0");
        display.setFont(new Font("Arial", Font.BOLD, 28));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);
        display.setBackground(new Color(40, 40, 40));
        display.setForeground(Color.WHITE);
        display.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(5, 4, 10, 10));
        buttonPanel.setBackground(new Color(30, 30, 30));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Button labels
        String[] buttons = {
                "C", "%", "⌫", "/",
                "7", "8", "9", "*",
                "4", "5", "6", "-",
                "1", "2", "3", "+",
                "0", ".", "="
        };

        // Create and add buttons
        for (String text : buttons) {
            JButton btn = new JButton(text);
            btn.setFont(new Font("Arial", Font.BOLD, 18));
            btn.setFocusPainted(false);
            btn.addActionListener(this);

            // Style buttons
            if (text.matches("[0-9]") || text.equals(".")) {
                btn.setBackground(new Color(70, 70, 70));
            } else if (text.equals("C") || text.equals("⌫")) {
                btn.setBackground(new Color(255, 100, 100));
            } else if (text.matches("[+\\-*/%=]")) {
                btn.setBackground(new Color(255, 160, 0));
            } else {
                btn.setBackground(new Color(100, 100, 100));
            }
            btn.setForeground(Color.WHITE);
            btn.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

            buttonPanel.add(btn);
        }

        // Layout
        setLayout(new BorderLayout());
        add(display, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();

        // Clear
        if (command.equals("C")) {
            currentInput.setLength(0);
            display.setText("0");
            isOperatorPressed = false;
            return;
        }

        // Backspace
        if (command.equals("⌫")) {
            if (currentInput.length() > 0) {
                currentInput.deleteCharAt(currentInput.length() - 1);
                display.setText(currentInput.length() == 0 ? "0" : currentInput.toString());
            }
            return;
        }

        // Number or decimal
        if (command.matches("[0-9]") || command.equals(".")) {
            if (isOperatorPressed) {
                currentInput.setLength(0);
                isOperatorPressed = false;
            }
            if (command.equals(".") && currentInput.toString().contains(".")) return;
            currentInput.append(command);
            display.setText(currentInput.toString());
            return;
        }

        // Operator
        if (command.matches("[+\\-*/%]")) {
            if (currentInput.length() == 0 && display.getText().equals("0")) return;

            if (!isOperatorPressed) {
                num1 = Double.parseDouble(display.getText());
            }

            operator = command.charAt(0);
            isOperatorPressed = true;
            return;
        }

        // Equals
        if (command.equals("=")) {
            if (currentInput.length() == 0 || isOperatorPressed) return;

            num2 = Double.parseDouble(currentInput.toString());
            result = calculate(num1, num2, operator);
            String resultStr = formatResult(result);
            display.setText(resultStr);
            currentInput.setLength(0);
            currentInput.append(resultStr);
            isOperatorPressed = true;
        }
    }

    private double calculate(double a, double b, char op) {
        return switch (op) {
            case '+' -> a + b;
            case '-' -> a - b;
            case '*' -> a * b;
            case '/' -> b != 0 ? a / b : Double.NaN;
            case '%' -> a % b;
            default -> 0;
        };
    }

    private String formatResult(double value) {
        if (Double.isNaN(value)) return "Error";
        if (value == (long) value) {
            return String.valueOf((long) value);
        } else {
            return String.valueOf(value);
        }
    }

    // Main method to run
    public static void main(String[] args) {
        SwingUtilities.invokeLater(Calculator::new);
    }
}