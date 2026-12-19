/**
 * Program Desc:
 * Represents a car owner in the State of Looney Tunes. Extends Citizen and
 * adds a license plate and the month and year the registration was issued.
 * @author Tobey Agapito
 * @version 1.0
 * @since 12/10/2026
 */
public class CarOwner extends Citizen {
    private String license;
    private int month;
    private int year;

    /**
     * No-arg constructor. Calls super(), sets license to "Not Assigned",
     * and sets month and year to 0.
     */
    public CarOwner() {
        super();
        license = "Not Assigned";
        month = 0;
        year = 0;
    }

    /**
     * Constructor that sets first name, last name, license, month, and year.
     *
     * @param inFirst   the owner's first name
     * @param inLast    the owner's last name
     * @param inLicense the owner's license plate
     * @param inMonth   the month the registration was issued
     * @param inYear    the year the registration was issued
     */
    public CarOwner(String inFirst, String inLast, String inLicense,
                    int inMonth, int inYear) {
        super(inFirst, inLast);
        license = inLicense;
        month = inMonth;
        year = inYear;
    }

    /**
     * Sets the owner's license plate.
     *
     * @param inLicense the license plate
     */
    public void setLicense(String inLicense) {
        license = inLicense;
    }

    /**
     * Returns the owner's license plate.
     *
     * @return the license plate
     */
    public String getLicense() {
        return license;
    }

    /**
     * Sets the month the registration was issued.
     *
     * @param inMonth the registration month
     */
    public void setMonth(int inMonth) {
        month = inMonth;
    }

    /**
     * Returns the month the registration was issued.
     *
     * @return the registration month
     */
    public int getMonth() {
        return month;
    }

    /**
     * Sets the year the registration was issued.
     *
     * @param inYear the registration year
     */
    public void setYear(int inYear) {
        year = inYear;
    }

    /**
     * Returns the year the registration was issued.
     *
     * @return the registration year
     */
    public int getYear() {
        return year;
    }

    /**
     * Returns the owner's name from Citizen plus the license and
     * registration month/year, separated by tabs so the output lines up.
     *
     * @return the car owner's information
     */
    public String toString() {
        return super.toString() +
               "\t\t" + license +
               "\t\t" + month + "/" + year;
    }
}