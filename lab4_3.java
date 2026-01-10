import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class lab4_3 {

    public static void main(String[] args) {

        JFrame f = new JFrame();
        f.setTitle("Hello program Phusit Phrommachat 68160163 N37");
        f.setSize(500, 200);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLayout(new BorderLayout());

        JPanel p1 = new JPanel();
        p1.setBackground(Color.pink);

        JPanel p2 = new JPanel();
        p2.setBackground(Color.LIGHT_GRAY);

        JLabel label1 = new JLabel("Enter name : ");
        JTextField nameBox = new JTextField(10);
        JButton b1 = new JButton("Send");
        JLabel greetingLabel = new JLabel("");


        p1.add(label1);
        p1.add(nameBox);
        p1.add(b1);


        p2.add(greetingLabel);

        f.add(p1, BorderLayout.CENTER);
        f.add(p2, BorderLayout.SOUTH);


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

        f.setVisible(true);
    }
}
