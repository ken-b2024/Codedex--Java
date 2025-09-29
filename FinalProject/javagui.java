package FinalProject;
import javax.swing.*;
import java.awt.*;

public class javagui {
     public static void main(String[] args) {
        JFrame frame = new JFrame("The Java Music Search Engine");
        frame.setSize(412, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        JLabel title = new JLabel("Enter Your Name!");
        title.setBounds(60, 0,300, 50);
        title.setFont(new Font("helvetica", Font.BOLD, 25));

        JLabel artistName = new JLabel("First Name");
        artistName.setBounds(20, 65, 75, 25);
        JTextField artist = new JTextField();
        artist.setBounds(110,65,250,25);

        JLabel songName = new JLabel("Last Name");
        songName.setBounds(20, 100, 75, 25);
        JTextField song = new JTextField();
        song.setBounds(110,100,250,25);

        JButton submit = new JButton("Send Greeting");
        submit.setBounds(180, 140,120, 25);

        JLabel setText = new JLabel("");
        setText.setBounds(110,200,250,25);
        setText.setFont(new Font("helvetica", Font.BOLD, 25));

        submit.addActionListener(e -> {
            String artistInput = artist.getText();
            String songInput = song.getText();
            setText.setText("Hello "+artistInput+" "+songInput+"!");
        });


        frame.add(title);
        frame.add(songName);
        frame.add(song);
        frame.add(artistName);
        frame.add(artist);
        frame.add(submit);
        frame.add(setText);

        frame.setVisible(true);
    }
}
