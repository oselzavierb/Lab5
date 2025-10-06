import java.util.Scanner;
import java.io.*;  //Note - Since we are using multiple classes from java.io, we can use the * wildcard vs listing each individually. Any 2+, it is best to use *

/**
 * Program Description:
 * 1) Reads grades from an input file, calculates the number of As, Bs, Cs, Ds, Fs,
 *    min, max, and average, and writes results to an output file.
 * 
 * @author Osel Belgica
 * @version v1.1
 * @since 10/5/2025
 */
public class Grades {

    public static void main(String[] args) throws IOException {  //look how small main() is when we divide and conquer into (resuable) methods! Only 4 lines!!!
        //String vars inFile, outFile for the file names
        String inFile = getInFile();  //set inFile using getInFile()
        String outFile = getOutFile();  //set outFile using getOutFile()

        //call processFile() with inFile and outFile as arguments
        processFile(inFile, outFile);
    }//end main

    /**
     * Uses Scanner to get and return input file name
     * @return name of file from Scanner  //NOTE - Description only for return
     */
    public static String getInFile() {
        //create String var
        String fileName;
        File file;
        //Create Scanner object tied to System.in (ie keyboard) and message to user like-Enter the name of the input file (ie input.txt).  
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter the name of the input file (e.g., input.txt): ");
        //Assign to String var from above via keyboard.nextLine()
        fileName = keyboard.nextLine();
        //create File var
        file = new File(fileName);
        //create a while loop pit to ensure that file .exists (remember if it exists, you don't need to be in the pit.  Think ! here
        while (!file.exists() || !file.isFile()) {
            //repeat message to user like-Enter the name of the input file (e.g., input.txt). Assign to String var from above via .nextLine()
            System.out.print("File not found. Please enter a valid input file name: ");
            fileName = keyboard.nextLine();
            //repeat create a new File object with temp as argument and assign to File var from above
            file = new File(fileName);
        }
        //return String var from above
        return fileName;
    }

    /**
     * Prompts the user for the output file name.
     * @return the name of the output file.
     */
    public static String getOutFile() {
        //Create a Scanner object tied to System.in (ie keyboard)
        Scanner keyboard = new Scanner(System.in);
        //Message to user
        System.out.print("Enter the name of the output file (e.g., output.txt): ");
        //return keyboard.nextLine() 
        return keyboard.nextLine();
    }

    /**
     * Processes the input file, calculates statistics, and writes results to the output file.
     * 
     * @param inFileName the name of the input file.
     * @param outFileName the name of the output file.
     * @throws IOException if an input or output error occurs.
     */
    public static void processFile(String inFileName, String outFileName) throws IOException {
        ////vars section
        //int var number to assign from Scanner input
        int number;
        //int var accumulators for As, Bs, Cs, Ds, Fs, min, max
        int As, Bs, Cs, Ds, Fs;
        int min;
        int max;
        //int vars for total, count
        int total, count;
        //double var for avg
        double avg;
        //int var set for each line of grades with 1 assigned
        int set = 1;

        ////Scanner and PrintWriter streams section
        //create File object to create a file from inFileName param
        File inFile = new File(inFileName);
        //create Scanner object with File object from above.  NOTE-You know this will work based on while pit in getInFile()
        Scanner inStream = new Scanner(inFile);
        //create PrintWriter object with inOutFile from method param.  NOTE-PrintWriter creates a new file or overwrites an existing file if using FileWriter.
        PrintWriter outStream = new PrintWriter(outFileName);

        //outer while loop to test if Scanner object .hasNextLine()
        while (inStream.hasNextLine()) {
            Scanner lineScanner = new Scanner(inStream.nextLine());  //Create a new scanner to process each line

            //set As=Bs=Cs=Ds=Fs=count=0 since new line of scores to average
            //set average to 0.0 since new line of scores to average
            As = Bs = Cs = Ds = Fs = count = 0;
            total = 0;
            avg = 0.0;
            min = Integer.MAX_VALUE;
            max = Integer.MIN_VALUE;
            //set number var to Scanner object using nextInt()
            if (lineScanner.hasNextInt()) {
                number = lineScanner.nextInt();
                min = max = number;//set min=max=number

                //inner while loop looking for sentinel (-1). -1 will cause while loop to stop reading. Think how you will use ! here
                while (number != -1) {
                    //if(number<min) set min to number
                    if (number < min) min = number;
                    //repeat the same except for max this time 
                    if (number > max) max = number;
                    //increment count since you will use this as the denominator to calculate average
                    count++;
                    //add number to the total accumulator. Think += here
                    total += number;

                    //if-else if section to set increment the proper letter grade accumulators
                    if (number >= 90)
                        As++;
                    else if (number >= 80)
                        Bs++;
                    else if (number >= 70)
                        Cs++;
                    else if (number >= 60)
                        Ds++;
                    else
                        Fs++;

                    //need to read in the next number using Scanner object with .nextInt().  You are in a while pit to process each grade for each line
                    if (lineScanner.hasNextInt()) {
                        number = lineScanner.nextInt();
                    } else {
                        break;
                    }
                }//end inner while
            }

            //Write to the PrintWriter object (i.e., outStream) like you would to the screen (i.e., .println("Set " + set + " of grades calculated"))
            outStream.println("Set " + set + " of grades calculated");
            set++;  //set++;

            //if to determine whether a line with -1 only, if so, count is still 0
            if (count == 0) {
                //print to PrintWriter object, No grades to average
                outStream.println("No grades to average");
            }
            //else{
            else {
                //print to PrintWriter object, Number of As: along with the value in the As accumulator
                outStream.println("Number of As: " + As);
                //repeat above for Bs, Cs, Ds, and Fs
                outStream.println("Number of Bs: " + Bs);
                outStream.println("Number of Cs: " + Cs);
                outStream.println("Number of Ds: " + Ds);
                outStream.println("Number of Fs: " + Fs);
                //print to PrintWriter object, The high score was: along with the value in max
                outStream.println("The high score was: " + max);
                //repeat above but for min
                outStream.println("The low score was: " + min);
                //compute avg. NOTE-Both total and count are integers. You will need to cast here (double).
                avg = (double) total / count;
                //print to PrintWriter object, The avg score is: nicely formatted to 1 decimal place
                outStream.printf("The avg score is: %.1f%n%n", avg);
            }//end else
        }//end while for each line

        //message out to the console screen (System.out.println("Grade processing is completed"))
        System.out.println("Grade processing is completed");
        //Perhaps a message out to console screen, You can retrieve the output file at, <output file location>
        System.out.println("You can retrieve the output file at: " + outFileName);

        //close the inStream and outStream using the .close() for each
        inStream.close();
        outStream.close();
    }//end processFile()
}//end Grades class
