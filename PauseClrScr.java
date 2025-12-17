//Import the Scanner Class
import java.util.Scanner;

public class PauseClrScr{
    static void clrscr(){
        //Initiate the Scanner Class - creating an instance of the class
        Scanner s = new Scanner(System.in);

        //Use the Scanner Class to pause program execution and to wait for user input in order to continue execution
        System.out.print("\nPress ENTER key to continue...");
        String ch = s.nextLine();

        //Clear the screen
        System.out.print("\f");
    }
}