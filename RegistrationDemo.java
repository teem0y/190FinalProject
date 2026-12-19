import java.io.*;

/**
 * Program Desc:
 * Driver for the Final Project. Reads the State of Looney Tunes registration
 * csv into a CarOwner array, then prints the list of car owners, the owners
 * with expired registration, and the owners whose registration expires in
 * three months or less to the output file.
 * @author Tobey Agapito
 * @version 1.0
 * @since 12/13/2026
 */
public class RegistrationDemo {
    /**
     * Main method. Runs the registration tracking system.
     *
     * @param args command-line arguments (not used)
     * @throws IOException if the input or output file cannot be opened
     */
    public static void main(String[] args) throws IOException {
        // 1. Create a RegistrationMethods object called dmv
        RegistrationMethods dmv = new RegistrationMethods();

        // 2. Set the input and output file names
        dmv.setFileNames();

        // 3. Get the number of car owners in the csv
        int size = dmv.getArraySize();

        // 4-5. Create ltState and fill it from the csv
        CarOwner[] ltState = new CarOwner[size];
        dmv.processTextToArray(ltState);

        // 6. Print all car owners
        dmv.printArrayToFile("List of Car Owners", ltState);

        // 7-8. Flag and print owners with expired registration
        CarOwner[] overdue = dmv.flagOverdueOwners(ltState);
        dmv.printArrayToFile("Owners with Expired Registration", overdue);

        // 9-10. Flag and print owners expiring in three months or less
        CarOwner[] almostDue = dmv.flagAlmostDueOwners(ltState);
        dmv.printArrayToFile("Owners with registration expiring in three months or less",
                             almostDue);

        // 11. Print where the output file is located
        System.out.println("The output file is located at: " + dmv.getOutputFileName());
    }
}