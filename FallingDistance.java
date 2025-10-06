import java.util.Scanner;

/**
 * Program Description
 * Creating a program that displays how far an object falls
 * with a given number of seconds.
 * @author Osel Belgica, oselzavierb@gmail.com
 * @version v1.0
 * @since 10/4/2025
 */

public class FallingDistance{ //Remove _Starter.
    //public constant for acceleration
    public static final double ACCELERATION = 9.8;  
    public static void main (String[] args) {
        Scanner keyboard = new Scanner(System.in);
        //double var for distance
        double distance;
        //int var for numOfSecs
        int numOfSecs;
        //Display Please enter how many seconds to compute:
        System.out.print("Please enter how many seconds to compute: ");
        //get input from user for numOfSecs
        numOfSecs = keyboard.nextInt();
        //Display Time(secs) Distance(m) such that the output lines up nicely.  Think escape chars here (ie \t
        System.out.println("Time(secs)\tDistance(m)");
        //Possibly add ========= under Time and Distance, see Lab5 output example
        System.out.println("========= \t=========");
        //for loop that runs for each second
        for (int time = 1; time <= numOfSecs; time++) {
            distance = getDistance(time);
            System.out.printf("%-9d\t%.1f%n", time, distance);
        } //end main
    }
    /**
     * Calculates the distance the object falls using the formula:
     * distance = 0.5 * ACCELERATION * time^2
     * 
     * @param time the number of seconds the object is falling
     * @return the distance the object has fallen.
     */
    //Create getDistance header with correct return type and parameter.  Since static method is calling, must be static. Can be public or private
        //the body just needs to be a single statement, a return that calculates distance.  See Lab5 for the formula
        public static double getDistance(int time) {
            return 0.5 * ACCELERATION * Math.pow(time, 2);
    }
}//end class