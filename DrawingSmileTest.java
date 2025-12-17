//Importing the GUI Class - JFrame
import javax.swing.JFrame;

 public class DrawingSmileTest{
    static void smileTest(){
        DrawSmiley smiley = new DrawSmiley();
        JFrame application = new JFrame();

        application.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        application.add(smiley);
        application.setVisible(true);
        application.setSize(250,250);
    }
}