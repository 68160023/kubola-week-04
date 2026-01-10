import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class lab4_2 {

    public static void main(String[] args) {

        JFrame f = new JFrame();
        f.setTitle("Hello program Phusit Phrommachat 68160163 N37");
        f.setSize(500, 300);
        f.setLayout(new FlowLayout());
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel label1 = new JLabel("Enter name : ");
        JTextField nameBox = new JTextField(10);
        JButton b1 = new JButton("Send");
        JLabel greetingLabel = new JLabel("");


        b1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = nameBox.getText().trim();
                if (name.isEmpty()) {
                    greetingLabel.setText("Please enter your name.");
                } else {
                    greetingLabel.setText("Hello " + name);
                }
            }
        });


        f.add(label1);
        f.add(nameBox);
        f.add(b1);
        f.add(greetingLabel);

        f.setVisible(true);
    }
}