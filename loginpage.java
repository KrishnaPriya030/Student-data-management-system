import java.awt.*;
import javax.swing.*;
public class Main{
    public static void main(String [] args){

        JFrame window=new JFrame("Student Managemnt System");
        window.setSize(500,500);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setLayout(new BorderLayout());
        window.setLocationRelativeTo(null);

        JLabel label=new JLabel("Student Managemnt System");
        label.setHorizontalAlignment(JLabel.CENTER);
        label.setBorder(BorderFactory.createEmptyBorder(40, 0,20, 0));
        label.setForeground(Color.WHITE);

        window.add(label,BorderLayout.NORTH);
        window.getContentPane().setBackground(Color.black);
    
       
        JPanel userPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JLabel username=new JLabel("Username:");
        JTextField userfield=new JTextField(15);
        userPanel.add(username);
        userPanel.add(userfield);
        JPanel passPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel password=new JLabel("Password:");
        JPasswordField passfield=new JPasswordField(15);
         passPanel.add(password);
        passPanel.add(passfield);


        JButton logbutton=new JButton("Login");
        JPanel panel =new JPanel();
         panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 60, 30, 60));
        panel.add(userPanel);
        panel.add(Box.createVerticalStrut(15));
        panel.add(passPanel);
        panel.add(Box.createVerticalStrut(20));
       
        logbutton.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(Box.createVerticalStrut(20));

        panel.add(logbutton);
       
        JPanel centrepanel=new JPanel(new GridBagLayout());
        centrepanel.add(panel);
        window.add(centrepanel, BorderLayout.CENTER);

         window.setVisible(true);
    }
}
