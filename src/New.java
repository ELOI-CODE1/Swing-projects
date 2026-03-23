package src;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import java.awt.*;

public class New {
    public static void main(String[] args) {

        Database.initialize();

        JFrame frame = new JFrame("CREATE ACCOUNT");
        JPanel panel = new JPanel(new GridLayout(5,2,10,10));

        JLabel name=new JLabel("Enter in your name: ");
        JTextField nameField=new JTextField();
        JLabel password=new JLabel("Enter in your password: ");
        JPasswordField passwordField=new JPasswordField();
        JLabel repeatPassword=new JLabel("Repeat the password: ");
        JPasswordField rPasswordField=new JPasswordField();
        JLabel button=new JLabel();
        JButton create=new JButton("SIGN UP");

        panel.add(name);
        panel.add(nameField);
        panel.add(password);
        panel.add(passwordField);
        panel.add(repeatPassword);
        panel.add(rPasswordField);
        panel.add(button);
        panel.add(create);


        create.addActionListener(e ->{
            String username=nameField.getText().trim();
            String dpassword=new String(passwordField.getPassword());
            String rpassword=new String(rPasswordField.getPassword());
            
            if (username.isEmpty()||dpassword.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please fill in all Fields!");
                return;
            }
            if (!dpassword.equals(rpassword)) {
                JOptionPane.showMessageDialog(frame, "Passwords do not match");
                return;
            }

            boolean success= Database.saveUser(username, dpassword);
            if (success) {
                JOptionPane.showMessageDialog(frame, "Account created!");
                nameField.setText("");
                passwordField.setText("");
                rPasswordField.setText("");

            } else{
                JOptionPane.showMessageDialog(frame, "Somethin went wrong");
            }

        });

        frame.add(panel);
        frame.pack();
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    }
}
