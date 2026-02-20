//Frontned
import java.awt.Color;
import java.awt.Font;

import javax.swing.*;
public class rockpapersissor extends JFrame{
    public rockpapersissor(){
        //invoke JFrame constructor and add title to the GUI
        super("Rock Paper Scissor");

        // set the size of the GUI
        setSize(450,574);

        //set layout to null
        setLayout(null);

        //terminate the java virtual machine when closing the gui
        setDefaultCloseOperation(EXIT_ON_CLOSE);


        //load  GUI in the center of the screen every time we run the application
        setLocationRelativeTo(null);

        //add gui components
        addGuiComponents();
    }
    private void addGuiComponents(){
        // create computer scorelabel
        JLabel computerScoreLabel1 = new JLabel("comupter 0");


        //set x,y coordinates and width/ height value

        computerScoreLabel1.setBounds(0,43,450,30);
      
        //set the font to have a font family of dialog,font weight of bold,and a font size of 26

        computerScoreLabel1.setFont(new Font("dialog",Font.BOLD, 26));

        //place the text in the center
        computerScoreLabel1.setHorizontalAlignment(SwingConstants.CENTER);

        //add to gui
        add(computerScoreLabel1);

        //create computer choice
        JLabel computerChoice = new JLabel("?");
        computerChoice.setBounds(175,118,98,81);
        computerChoice.setFont(new Font("dialog",Font.PLAIN,18));
        computerChoice.setHorizontalAlignment(SwingConstants.CENTER);


        //create a black order around
        computerChoice.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        add(computerChoice);

    }
}