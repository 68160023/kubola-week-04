
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class lab4_6 {

    public static void main(String[] args) {

        JFrame win = new JFrame("Easy Math Quiz");
        win.setSize(500, 300);
        win.setLocationRelativeTo(null);
        win.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setBackground(Color.pink);
        panel.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 50));

        Font font = new Font("Serif", Font.PLAIN, 40);

        int n1 = (int)(Math.random() * 10);
        int n2 = (int)(Math.random() * 10);

        char[] ops = {'+', '-', '*'};
        char op = ops[(int)(Math.random() * 3)];

        int ans = 0;
        switch (op) {
            case '+': ans = n1 + n2; break;
            case '-': ans = n1 - n2; break;
            case '*': ans = n1 * n2; break;
        }

        JLabel lbl1 = new JLabel(String.valueOf(n1));
        JLabel lblOp = new JLabel(String.valueOf(op));
        JLabel lbl2 = new JLabel(String.valueOf(n2));
        JLabel lblEq = new JLabel("=");

        JTextField txtAns = new JTextField(3);
        JButton btnCheck = new JButton("Check");
        JLabel lblResult = new JLabel("");

        lbl1.setFont(font);
        lblOp.setFont(font);
        lbl2.setFont(font);
        lblEq.setFont(font);
        txtAns.setFont(font);
        lblResult.setFont(new Font("Serif", Font.BOLD, 40));
        lblResult.setForeground(Color.RED);

        int finalAns = ans;
        btnCheck.addActionListener(e -> {
            int userAns = Integer.parseInt(txtAns.getText());
            if (userAns == finalAns) {
                lblResult.setText("Excellent!");
            } else {
                lblResult.setText("Wrong!");
            }
        });

        panel.add(lbl1);
        panel.add(lblOp);
        panel.add(lbl2);
        panel.add(lblEq);
        panel.add(txtAns);
        panel.add(btnCheck);
        panel.add(lblResult);

        win.add(panel);
        win.setVisible(true);
    }
}
