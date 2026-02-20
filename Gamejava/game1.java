import javax.swing.*;

public class game1 {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run(){
                //a rock paper scissor object
                rockpapersissor r1 = new rockpapersissor();


                //display the GUI
               r1.setVisible(true);
            }
        });
    }
}