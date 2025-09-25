import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class rules extends JFrame implements ActionListener {
    String name;
    JButton back,Start;
    rules(String name){
        this.name = name;
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JLabel welcome = new JLabel("Welcome " + name + " To Simple Minds. All the best");
        welcome.setBounds(50,20,700,30);
        welcome.setFont(new Font("Viner Hand ITC",Font.BOLD,28));
        welcome.setForeground(new Color(30,144,254));
        add(welcome);

        JLabel rules = new JLabel();
        rules.setBounds(20,90,700,350);
        rules.setFont(new Font("Tahoma",Font.PLAIN,16));
        rules.setText(
            "<html>" +
                "1. <b>Honesty First:</b> No cheating, use of unfair means, or external help." + "<br><br>" +
                "2. <b>Time Bound:</b> Each question must be answered within the given time limit." + "<br><br>" +
                "3. <b>One Attempt Only:</b> Once submitted, an answer cannot be changed." + "<br><br>" +
                "4. <b>No Negative Behavior:</b> Maintain discipline; avoid disturbing others." + "<br><br>" +
                "5. <b>Scoring:</b> Each correct answer earns points; wrong answers may have no penalty (or negative marking if specified)." + "<br><br>" +
                "6. <b>No External Aids:</b> Unless mentioned, calculators, phones, or internet searches are not allowed." + "<br><br>" +
                "7. <b>Team Quizzes:</b> Discuss only within your team; cross-team discussions are not allowed." + "<br><br>" +
                "8. <b>Tie-Breakers:</b> In case of equal scores, tie-breaker rounds/questions will decide the winner." + "<br><br>" +
                "9. <b>Respect Time:</b> Late submissions will not be accepted." + "<br><br>" +
                "10. <b>Decision Final:</b> The quizmaster/judges’ decision will be final and binding." + "<br><br>" +
            "</html>"

        );
        add(rules);

        back = new JButton("Back");
        back.setBounds(250,500,100,30);
        back.setBackground(new Color(30,144,254));
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        add(back);

        Start = new JButton("Start");
        Start.setBounds(400,500,100,30);
        Start.setBackground(new Color(30,144,254));
        Start.setForeground(Color.WHITE);
        Start.addActionListener(this);
        add(Start);


        setSize(800,650);
        setLocation(280,50);
        setVisible(true);
    }


    public void actionPerformed(ActionEvent ae){
        if (ae.getSource() == Start){
            setVisible(false);
            new Quiz(name);
        }else {
            setVisible(false);
            new Login();
        }

    }

    public static void main(String[] args) {
        new rules("User");
    }
}
