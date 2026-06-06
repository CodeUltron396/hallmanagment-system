import javax.swing.*;
import java.io.*;

public class LoginGUI {

    public LoginGUI(){

        JFrame frame = new JFrame("Admin Login");
        frame.setSize(350,220);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel userLabel = new JLabel("Username");
        userLabel.setBounds(40,40,100,25);

        JTextField userField = new JTextField();
        userField.setBounds(140,40,150,25);

        JLabel passLabel = new JLabel("Password");
        passLabel.setBounds(40,80,100,25);

        JPasswordField passField = new JPasswordField();
        passField.setBounds(140,80,150,25);

        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(120,130,100,30);

        frame.add(userLabel);
        frame.add(userField);
        frame.add(passLabel);
        frame.add(passField);
        frame.add(loginBtn);

        loginBtn.addActionListener(e -> {

            String user = userField.getText();
            String pass = new String(passField.getPassword());

            try(BufferedReader br = new BufferedReader(new FileReader("admin.txt"))) {

                String line;

                while((line = br.readLine()) != null){

                    String data[] = line.split(",");

                    if(user.equals(data[0]) && pass.equals(data[1])){

                        new AdminDashboard();
                        frame.dispose();
                        return;

                    }
                }

                JOptionPane.showMessageDialog(frame,"Invalid Login");

            }catch(Exception ex){

                JOptionPane.showMessageDialog(frame,"Error reading admin file");

            }

        });

        frame.setVisible(true);
    }

    public static void main(String[] args){

        new LoginGUI();

    }
}