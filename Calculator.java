import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Calculator extends JFrame implements ActionListener {

    JTextField display = new JTextField();
    double num1 = 0;
    String op = "";
    boolean newNumber = true;

    public Calculator() {
        setTitle("Calculator");
        setSize(300, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        display.setFont(new Font("Arial", Font.BOLD, 26));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);
        display.setText("0");
        add(display, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(5, 4, 5, 5));
        String[] buttons = {
            "C", "DEL", "/", "*",
            "7", "8", "9", "-",
            "4", "5", "6", "+",
            "1", "2", "3", "=",
            "0", "."
        };

        for (String text : buttons) {
            JButton b = new JButton(text);
            b.setFont(new Font("Arial", Font.BOLD, 18));
            b.addActionListener(this);
            panel.add(b);
        }
        add(panel, BorderLayout.CENTER);
    }

    public void calculate() {
        double num2 = Double.parseDouble(display.getText());
        double result = 0;

        if (op.equals("+")) {
            result = num1 + num2;
        } else if (op.equals("-")) {
            result = num1 - num2;
        } else if (op.equals("*")) {
            result = num1 * num2;
        } else if (op.equals("/")) {
            if (num2 == 0) {
                display.setText("Error");
                op = "";
                newNumber = true;
                return;
            }
            result = num1 / num2;
        }

        if (result == (long) result) {
            display.setText(String.valueOf((long) result));
        } else {
            display.setText(String.valueOf(result));
        }
    }

    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();

        if (Character.isDigit(cmd.charAt(0))) {
            if (newNumber || display.getText().equals("0")) {
                display.setText(cmd);
            } else {
                display.setText(display.getText() + cmd);
            }
            newNumber = false;

        } else if (cmd.equals(".")) {
            if (newNumber) {
                display.setText("0.");
                newNumber = false;
            } else if (!display.getText().contains(".")) {
                display.setText(display.getText() + ".");
            }

        } else if (cmd.equals("C")) {
            display.setText("0");
            num1 = 0;
            op = "";
            newNumber = true;

        } else if (cmd.equals("DEL")) {
            String t = display.getText();
            if (t.length() > 1 && !newNumber) {
                display.setText(t.substring(0, t.length() - 1));
            } else {
                display.setText("0");
                newNumber = true;
            }

        } else if (cmd.equals("=")) {
            if (!op.equals("")) {
                calculate();
                op = "";
                newNumber = true;
            }

        } else {
            if (display.getText().equals("Error")) {
                display.setText("0");
            }
            if (!op.equals("") && !newNumber) {
                calculate();
            }
            num1 = Double.parseDouble(display.getText());
            op = cmd;
            newNumber = true;
        }
    }

    public static void main(String[] args) {
        Calculator calc = new Calculator();
        calc.setVisible(true);
    }
}
