import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class lab4_4 {

    public static void main(String[] args) {

        JFrame f = new JFrame("Grade Calculator");
        f.setSize(300, 200);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLayout(new FlowLayout());


        JTextField midField = new JTextField(5);
        JTextField finalField = new JTextField(5);
        JTextField homeworkField = new JTextField(5);

        JButton submitBtn = new JButton("Submit");


        JLabel gradeLabel = new JLabel("");


        f.add(midField);
        f.add(finalField);
        f.add(homeworkField);
        f.add(submitBtn);
        f.add(gradeLabel);

        submitBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int mid = Integer.parseInt(midField.getText().trim());
                    int fin = Integer.parseInt(finalField.getText().trim());
                    int hw = Integer.parseInt(homeworkField.getText().trim());


                    if(mid < 0 || mid > 30 || fin < 0 || fin > 30 || hw < 0 || hw > 40) {
                        gradeLabel.setText("place number agin");
                        return;
                    }

                    int total = mid + fin + hw;
                    String grade;


                    if(total >= 80) grade = "A";
                    else if(total >= 70) grade = "B";
                    else if(total >= 60) grade = "C";
                    else if(total >= 50) grade = "D";
                    else grade = "F";


                    gradeLabel.setText("Grade: " + grade);

                } catch (NumberFormatException ex) {
                    gradeLabel.setText("place only number");
                }
            }
        });

        f.setVisible(true);
    }
}