import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class Score extends JFrame implements ActionListener {

    JButton submit,Exit;
    Score(String name, int score){
        setBounds(350,100,700,550);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/score.png"));
        Image i2 = i1.getImage().getScaledInstance(300,200,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0 ,200,300,200);
        add(image);

        JLabel heading = new JLabel("Thankyou " + name + " For Playing Simple Minds ");
        heading.setBounds(45,30,700,30);
        heading.setFont(new Font("Tahoma",Font.PLAIN,26));
        add(heading);

        JLabel lblscore = new JLabel("Your Score Is - " + score);
        lblscore.setBounds(350,200,300,30);
        lblscore.setFont(new Font("Tahoma",Font.PLAIN,26));
        add(lblscore);

        submit = new JButton("Play again");
        submit.setBounds(340,270,120,30);
        submit.setBackground(new Color(30,144,255));
        submit.setForeground(Color.WHITE);
        submit.addActionListener(this);
        add(submit);

        Exit = new JButton("Exit");
        Exit.setBounds(480,270,120,30);
        Exit.setBackground(new Color(30,144,255));
        Exit.setForeground(Color.WHITE);
        Exit.addActionListener(this);
        add(Exit);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e){
        if (e.getSource() == submit) {
            setVisible(false);
            new Login();
        } else if (e.getSource() == Exit) {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new Score("user",0);
    }
}
