/**
 * Program Desc:
 * Represents a citizen of the State of Looney Tunes with a first and last
 * name. Citizen is the superclass of CarOwner.
 * @author Tobey Agapito
 * @version 1.0
 * @since 12/10/2026
 */
public class Citizen {
    private String firstName;
    private String lastName;

    /**
     * No-arg constructor. Sets firstName and lastName to "No Name".
     */
    public Citizen() {
        firstName = "No Name";
        lastName = "No Name";
    }

    /**
     * Constructor that sets the first and last name.
     *
     * @param inFirst the citizen's first name
     * @param inLast  the citizen's last name
     */
    public Citizen(String inFirst, String inLast) {
        firstName = inFirst;
        lastName = inLast;
    }

    /**
     * Sets the citizen's first name.
     *
     * @param inFirst the first name
     */
    public void setFirstName(String inFirst) {
        firstName = inFirst;
    }

    /**
     * Returns the citizen's first name.
     *
     * @return the first name
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Sets the citizen's last name.
     *
     * @param inLast the last name
     */
    public void setLastName(String inLast) {
        lastName = inLast;
    }

    /**
     * Returns the citizen's last name.
     *
     * @return the last name
     */
    public String getLastName() {
        return lastName;
    }

    /**
     * Returns the citizen's first name, a space, and last name.
     *
     * @return the citizen's full name
     */
    public String toString() {
        return firstName + " " + lastName;
    }
}