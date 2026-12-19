import java.io.*;
import java.util.Arrays;
import java.util.Scanner;

/**
 * Program Desc:
 * Methods for the State of Looney Tunes license registration tracking
 * system. Reads car owners from a csv file into an array, prints arrays to
 * an output file, and flags owners whose registration has expired or will
 * expire in three months or less.
 * @author Tobey Agapito
 * @version 1.0
 * @since 12/13/2026
 */
public class RegistrationMethods {
    private String inputFileName;
    private String outputFileName;
    public static final int REG_MONTH = 4;
    public static final int REG_YEAR = 2026;

    /**
     * Prompts the user for the location of the csv file and holds the user
     * until a path to an existing file is entered. Then prompts the user for
     * the location of the output file.
     */
    public void setFileNames() {
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter the file/path of the registration csv file: ");
        inputFileName = keyboard.nextLine();
        File file = new File(inputFileName);

        while (!file.exists()) {
            System.out.println("The file " + inputFileName + " was not found.");
            System.out.print("Enter the file/path of the registration csv file: ");
            inputFileName = keyboard.nextLine();
            file = new File(inputFileName);
        }

        System.out.print("Enter the file/path for the output file: ");
        outputFileName = keyboard.nextLine();
    }

    /**
     * Returns the number of lines in the input file that have data,
     * not counting the header line.
     *
     * @return the number of car owners in the input file
     * @throws IOException if the input file cannot be opened
     */
    public int getArraySize() throws IOException {
        File file = new File(inputFileName);
        Scanner input = new Scanner(file);
        int count = 0;

        input.nextLine();

        while (input.hasNextLine()) {
            input.nextLine();
            count++;
        }

        input.close();
        return count;
    }

    /**
     * Reads each line of the csv file, splits it on commas, and adds a new
     * CarOwner object to the array passed in.
     *
     * @param inArray the CarOwner array to fill
     * @throws IOException if the input file cannot be opened
     */
    public void processTextToArray(CarOwner[] inArray) throws IOException {
        File file = new File(inputFileName);
        Scanner inputStream = new Scanner(file);
        int element = 0;

        String input = inputStream.nextLine();

        while (inputStream.hasNextLine()) {
            input = inputStream.nextLine();
            String[] tokens = input.split(",");

            String last = tokens[0].trim();
            String first = tokens[1].trim();
            String license = tokens[2].trim();
            int month = Integer.parseInt(tokens[3].trim());
            int year = Integer.parseInt(tokens[4].trim());

            inArray[element] = new CarOwner(first, last, license, month, year);
            element++;
        }

        inputStream.close();
    }

    /**
     * Prints the message header followed by each CarOwner in the array to
     * the output file. FileWriter is set to append so each list is added
     * below the previous one.
     *
     * @param inMsg   the message header
     * @param inArray the CarOwner array to print
     * @throws IOException if the output file cannot be opened
     */
    public void printArrayToFile(String inMsg, CarOwner[] inArray) throws IOException {
        FileWriter fwriter = new FileWriter(outputFileName, true);
        PrintWriter outputFile = new PrintWriter(fwriter);

        outputFile.println(inMsg);

        for (int i = 0; i < inArray.length; i++)
            outputFile.println(inArray[i]);

        outputFile.println();
        outputFile.close();
    }

    /**
     * Generates and returns an array of owners whose registration has
     * expired, meaning it is over 12 months old based on REG_MONTH and
     * REG_YEAR.
     *
     * @param inArray the array of all car owners
     * @return an array of owners with expired registration
     */
    public CarOwner[] flagOverdueOwners(CarOwner[] inArray) {
        int count = 0;

        for (int i = 0; i < inArray.length; i++) {
            int monthsOld = (REG_YEAR - inArray[i].getYear()) * 12 +
                            (REG_MONTH - inArray[i].getMonth());
            if (monthsOld > 12)
                count++;
        }

        CarOwner[] overdue = new CarOwner[count];
        int element = 0;

        for (int i = 0; i < inArray.length; i++) {
            int monthsOld = (REG_YEAR - inArray[i].getYear()) * 12 +
                            (REG_MONTH - inArray[i].getMonth());
            if (monthsOld > 12) {
                overdue[element] = inArray[i];
                element++;
            }
        }

        return overdue;
    }

    /**
     * Generates and returns an array of owners whose registration will
     * expire in three months or less, meaning it is 10 to 12 months old
     * based on REG_MONTH and REG_YEAR.
     *
     * @param inArray the array of all car owners
     * @return an array of owners whose registration is almost due
     */
    public CarOwner[] flagAlmostDueOwners(CarOwner[] inArray) {
        int count = 0;

        for (int i = 0; i < inArray.length; i++) {
            int monthsOld = (REG_YEAR - inArray[i].getYear()) * 12 +
                            (REG_MONTH - inArray[i].getMonth());
            if (monthsOld >= 10 && monthsOld <= 12)
                count++;
        }

        CarOwner[] almostDue = new CarOwner[count];
        int element = 0;

        for (int i = 0; i < inArray.length; i++) {
            int monthsOld = (REG_YEAR - inArray[i].getYear()) * 12 +
                            (REG_MONTH - inArray[i].getMonth());
            if (monthsOld >= 10 && monthsOld <= 12) {
                almostDue[element] = inArray[i];
                element++;
            }
        }

        return almostDue;
    }

    /**
     * Returns the path of the output file so that users know where to get
     * the output file.
     *
     * @return the output file/path
     */
    public String getOutputFileName() {
        return outputFileName;
    }
}