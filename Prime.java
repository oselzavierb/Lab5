import java.util.Scanner;

/**
 * Program Description
 * Creating a program that tells the user whether the original number
 * is prime or not.
 * 
 * @author Osel Belgica, oselzavierb@gmail.com
 * @version v1.0
 * @since 10/4/2025
 */
public class Prime{ //Remove _Starter.
    public static void main (String[] args) {
        //boolean var isPrime
        boolean isPrime;
        //int var number
        int number;                 //original number to test
        //String var playAgain
        String playAgain;           //string to test to calc another number
        Scanner console = new Scanner(System.in);
        //do{ //get program working first and then incorporate do while to play again
        do {
            //Display message to user, something like Enter a whole number>2 (ie 19) to test if prime
            System.out.print("Enter a whole number>2 (ie 19) to test if prime: ");
            number = console.nextInt();
            //Create a Scanner object or JOptionPane to get user input and assign to number 
            //set isPrime to the result of testForPrime(number)
            isPrime = testForPrime(number);
            //if else to test if isPrime.  Display number and whether prime.
            if (isPrime) {
                System.out.println(number + " is prime");
            } else {
                System.out.println(number + " is not prime");
            }
            //Display message to test another number, something like Enter yes to test another number, no to quit
            System.out.print("Enter yes to test another number, no to quit: ");
            //set playAgain to user choice
            playAgain = console.next().toLowerCase();
        //}//while to see if playAgain is String yes (recommend method that ignores case
    }while (playAgain.equals("yes"));
    }//end main

    /**
    * Insert javadocs here - description, @param, @return
    * @param inNumber is the number to be checked
    * @return true if number is prime.
    */
    //write header here for testForPrime.  Can be public or private, but needs to be static.  Return type? Needs 1 param
    public static boolean testForPrime(int inNumber) {
        if (inNumber <= 1) {
            return false;
        }
    
        //int var inNumberSqRt   //gets input from user and takes square root.  this shortens the testing and makes more efficient
        int inNumberSqRt;
        //set inNumberSqRt to (int)Math.sqrt(param var).  NOTE:We need to cast as an int.
        inNumberSqRt = (int)Math.sqrt(inNumber);
        //boolean var isPrimeMeth set to true, assumes number is prime
        boolean isPrimeMeth = true;
        for(int i=2;isPrimeMeth&&i<=inNumberSqRt;i++){  //declare and set int var to 2  //Can start here vs 1 for one less run
           //create an if to see if inNumber is divisible by i
           if (inNumber % i == 0) {
                //if true set isPrimeMeth=?
                isPrimeMeth = false;
        }
    }
        //return ?
        return isPrimeMeth;
    }//end testForPrime
}//end Prime