import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class About extends JFrame implements ActionListener {
    About(){
        setBounds(400,100,600,500);
        setLayout(null);
        setTitle("About Notepad");
        getContentPane().setBackground(new Color(255, 248, 220));


        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/windows.png"));
        Image i2 = i1.getImage().getScaledInstance(300,60,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel header = new JLabel(i3);
        header.setBounds(70,40,400,80);
        add(header);

        ImageIcon i4 = new ImageIcon(ClassLoader.getSystemResource("icons/notepad.png"));
        Image i5 = i4.getImage().getScaledInstance(70,70,Image.SCALE_DEFAULT);
        ImageIcon i6 = new ImageIcon(i5);
        JLabel icon = new JLabel(i6);
        icon.setBounds(50,180,70,70);
        add(icon);

        JLabel text = new JLabel("<html><body>\n" +
                "    <p>Microsoft Windows<br>\n" +
                "    Version 22H2 (OS Build 19045.5965)<br>\n" +
                "    © Microsoft Corporation. All rights reserved.</p>\n" +
                "\n" +
                "    <p>The Windows 10 Home Single Language operating system and its user interface are protected by trademark and other pending or existing intellectual property rights in the United States and other countries/regions.</p>\n" +
                "\n" +
                "    <p>This product is licensed under the \n" +
                "        <a class=\"link\" href=\"https://www.microsoft.com/en-us/useterms\">Microsoft Software License Terms</a> to:<br>\n" +
                "        <strong>Gaurav Jain</strong>\n" +
                "    </p>\n" +
                "</body></html>");
        text.setBounds(150,100,400,300);
        text.setFont(new Font("San Serif",Font.PLAIN,14
        ));
        add(text);

        JButton b1 = new JButton("OK");
        b1.setBounds(150,350,120,25);
        b1.addActionListener(this);
        add(b1);

//        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new About();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        this.setVisible(false);
    }
}
