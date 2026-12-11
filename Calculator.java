
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculator implements ActionListener {

    JFrame frame;
    JTextField first, second;
    JButton add, sub, mul, div;
    JLabel result;

    public Calculator() {

        frame = new JFrame("Black Calculator");

        first = new JTextField();
        second = new JTextField();

        add = new JButton("+");
        sub = new JButton("-");
        mul = new JButton("*");
        div = new JButton("/");

        result = new JLabel("Result:");

        frame.setLayout(null);
        frame.getContentPane().setBackground(Color.BLACK);

        first.setBounds(50, 30, 230, 35);
        second.setBounds(50, 80, 230, 35);

        add.setBounds(50, 140, 50, 35);
        sub.setBounds(110, 140, 50, 35);
        mul.setBounds(170, 140, 50, 35);
        div.setBounds(230, 140, 50, 35);

        result.setBounds(50, 200, 250, 30);

        first.setEditable(true);
        second.setEditable(true);

        first.setBackground(Color.DARK_GRAY);
        second.setBackground(Color.DARK_GRAY);

        first.setForeground(Color.WHITE);
        second.setForeground(Color.WHITE);

        first.setCaretColor(Color.WHITE);
        second.setCaretColor(Color.WHITE);

        JButton[] buttons = {add, sub, mul, div};

        for (JButton btn : buttons) {
            btn.setBackground(Color.BLACK);
            btn.setForeground(Color.WHITE);
            btn.setFocusPainted(false);
        }

        result.setForeground(Color.WHITE);

        frame.add(first);
        frame.add(second);
        frame.add(add);
        frame.add(sub);
        frame.add(mul);
        frame.add(div);
        frame.add(result);

        add.addActionListener(this);
        sub.addActionListener(this);
        mul.addActionListener(this);
        div.addActionListener(this);

        frame.setSize(350, 300);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        try {
            double a = Double.parseDouble(first.getText());
            double b = Double.parseDouble(second.getText());

            double answer;

            if (e.getSource() == add) {
                answer = a + b;
            }
            else if (e.getSource() == sub) {
                answer = a - b;
            }
            else if (e.getSource() == mul) {
                answer = a * b;
            }
            else {
                if (b == 0) {
                    result.setText("Cannot divide by zero!");
                    return;
                }
                answer = a / b;
            }

            result.setText("Result: " + answer);

        } catch (NumberFormatException ex) {
            result.setText("Enter valid numbers!");
        }
    }

    public static void main(String[] args) {
        new Calculator();
    }
}
