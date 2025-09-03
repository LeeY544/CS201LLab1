package CS201LLab1;
import java.util.Scanner;
//NAME:  Yenghoua Lee
//DATE:  9 - 3 - 25
//LAB TIME: 12:00 - 2:30
//PROGRAM: 1
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.println("Welcome to CS201L - Lab1!");

        //declare variables used
        int x1, x2, y1, y2;
        double dist1, dist2;
        char choice;
        String inputLine;
        Scanner input = new Scanner(System.in);

        //get choice from the user
        System.out.print("\nHow would you like to get your 4 values: enter(e) or generate(g)? ");
        inputLine = input.nextLine();
        choice = inputLine.charAt(0);

        //allow user to enter both points (1 point has been done for you)
        //x2 and y2 are open to accept to inputs
        if (choice == 'e') {
            System.out.println("Enter the 4 values separated by spaces: ");
            x1 = input.nextInt();
            y1 = input.nextInt();
            x2 = input.nextInt();
            y2 = input.nextInt();

            if (!((x1 >= -10 && x1 <= 10) &&
                (y1 >= -10 && y1 <= 10) && (x2 >= -10 && x2 <= 10) &&
                (y2 >= -10 && y2 <= 10))){
                System.out.println("A value entered was not valid"); 
                return;                       
            }

        }
        //generate a value from -10 to 10 for both points (1 point has been done for you)
        //x2 and y2 are assigned a random integer
        else if (choice == 'g') {
            x1 = (int)(Math.random() * 21) - 10;
            y1 = (int)(Math.random() * 21) - 10;
            x2 = (int)(Math.random() * 21) - 10;
            y2 = (int)(Math.random() * 21) - 10;
         }
        else {
            System.out.println("The value " + choice + " is not a valid option!");
            return;
        }
        //print both points
        //point 2 is printed as well
        System.out.println("Point 1: (" + x1 + ", " + y1 + ")");
        System.out.println("Point 2: (" + x2 + ", " + y2 + ")");


        //calculate dist1 & dist2 (the distance from each point to the origin)
        //calculations for dist2 is made
        dist1 = Math.pow(Math.pow((x1-0),2) + Math.pow((y1-0),2),.5);
        dist2 = Math.pow(Math.pow((x2-0),2) + Math.pow((y2-0),2),.5);

        //determine which is distance closer to the origin and print
        //Used if else statements to determine which point is closer to the origin
        if (dist1 < dist2) {
            System.out.println("Point 1 is closer to the origin.");
        } else if (dist2 < dist1) {
            System.out.println("Point 2 is closer to the origin.");
        } else {
            System.out.println("Both points are the same distance from the origin.");
        }

        //close scanner
        input.close();
    }
}