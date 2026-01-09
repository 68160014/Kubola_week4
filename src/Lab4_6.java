import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Lab4_6 {
    public static void main(String[] args) {

        int n1 = (int) (Math.random() * 10);

        int n2 = (int) (Math.random() * 10);


        char op;
        int ans;
        int r = (int) (Math.random() * 3);

        if (r == 0) {
            op = '+';
            ans = n1 + n2;
        } else if (r == 1) {
            op = '-';
            ans = n1 - n2;

        } else if (r == 2) {
            op = 'x';
            ans = n1 * n2;

            JFrame win = new JFrame("Easy Math Quiz");
            win.setBounds(100, 100, 500, 300);

            JPanel subwin = new JPanel();
            subwin.setBackground(Color.PINK);

            JLabel label1 = new JLabel("" + n1);
            label1.setSize(30, 40);
            label1.setBackground(Color.gray);

            label1.setFont(new Font("Serif", Font.PLAIN, 40));
            subwin.add(label1);

            JLabel label3 = new JLabel(""+op);
            label3.setSize(30, 40);
            label1.setBackground(Color.gray);

            label3.setFont(new Font("Serif", Font.PLAIN, 40));
            subwin.add(label3);

            JLabel label2 = new JLabel("" + n2);
            label2.setSize(30, 40);
            label2.setBackground(Color.gray);

            label2.setFont(new Font("Serif", Font.PLAIN, 40));
            subwin.add(label2);

            JLabel label4 = new JLabel(" = ");
            label4.setSize(30, 40);
            label4.setBackground(Color.gray);

            label4.setFont(new Font("Serif", Font.PLAIN, 40));
            subwin.add(label4);

            JTextField ansbox = new JTextField(2);
            ansbox.setFont(new Font("Serif", Font.PLAIN, 30));
            subwin.add(ansbox);

            JButton b1 = new JButton("Check");
            b1.setFont(new Font("Serif", Font.PLAIN, 20));
            subwin.add(b1);

            JLabel labelresult = new JLabel();
            labelresult.setSize(30, 40);
            labelresult.setBackground(Color.gray);
            labelresult.setFont(new Font("Serif", Font.PLAIN, 40));
            subwin.add(labelresult);

            b1.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    String str = ansbox.getText();
                    int userans = Integer.parseInt(str);
                    if (ans == userans) {
                        labelresult.setText("Excellent!");
                    } else {
                        labelresult.setText("Try again");
                    }
                }
            });
            win.add(subwin);
            win.setVisible(true);


        }

    }
}


