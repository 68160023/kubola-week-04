
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class lab4_7 {

    static int n1, n2, ans;
    static char op;
    static int count = 1;
    static int score = 0;

    public static void main(String[] args) {

        JFrame win = new JFrame("Easy Math Quiz (10 Questions)");
        win.setSize(520, 300);
        win.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        win.setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setBackground(Color.lightGray);

        Font font = new Font("Serif", Font.PLAIN, 40);

        JLabel lblQuestion = new JLabel();
        lblQuestion.setFont(font);

        JTextField txtAns = new JTextField(3);
        txtAns.setFont(font);

        JButton btnCheck = new JButton("Check");

        generateQuestion(lblQuestion);

        btnCheck.addActionListener(e -> {
            int userAns = Integer.parseInt(txtAns.getText());
            if (userAns == ans) score++;

            count++;
            txtAns.setText("");

            if (count > 10) {
                JOptionPane.showMessageDialog(
                        win,
                        "Your score: " + score + " / 10"
                );
                win.dispose();
            } else {
                generateQuestion(lblQuestion);
            }
        });

        panel.add(lblQuestion);
        panel.add(txtAns);
        panel.add(btnCheck);

        win.add(panel);
        win.setVisible(true);
    }

    static void generateQuestion(JLabel lbl) {
        n1 = (int)(Math.random() * 10);
        n2 = (int)(Math.random() * 10);

        char[] ops = {'+', '-', '*'};
        op = ops[(int)(Math.random() * 3)];

        switch (op) {
            case '+': ans = n1 + n2; break;
            case '-': ans = n1 - n2; break;
            case '*': ans = n1 * n2; break;
        }

        lbl.setText("Q" + count + ": " + n1 + " " + op + " " + n2 + " = ");
    }
}
