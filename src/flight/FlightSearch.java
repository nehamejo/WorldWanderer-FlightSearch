package flight;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Arrays;
import java.util.List;

public class FlightSearch {

    private String departureDate;
    private String departureAirportCode;
    private boolean emergencyRowSeating;
    private String returnDate;
    private String destinationAirportCode;
    private String seatingClass;
    private int adultPassengerCount;
    private int childPassengerCount;
    private int infantPassengerCount;

    // -------------------------------------------------------------------------
    // Main method to validate all search parameters
    // -------------------------------------------------------------------------
    public boolean runFlightSearch(String departureDate, String departureAirportCode, boolean emergencyRowSeating,
                                   String returnDate, String destinationAirportCode, String seatingClass,
                                   int adultPassengerCount, int childPassengerCount, int infantPassengerCount) {

        // -------------------- Condition 1: passenger total --------------------
        int totalPassengers = adultPassengerCount + childPassengerCount + infantPassengerCount;
        if (totalPassengers < 1 || totalPassengers > 9) {
            return false;
        }

        // -------------------- Condition 2: children restrictions --------------
        if (childPassengerCount > 0 &&
                (seatingClass.equals("first") || emergencyRowSeating)) {
            return false;
        }

        // -------------------- Condition 3: infant restrictions ----------------
        if (infantPassengerCount > 0 &&
                (seatingClass.equals("business") || emergencyRowSeating)) {
            return false;
        }

        // -------------------- Condition 4: children with adults ---------------
        if (childPassengerCount > adultPassengerCount * 2) {
            return false;
        }

        // -------------------- Condition 5: infants on adult laps --------------
        if (infantPassengerCount > adultPassengerCount) {
            return false;
        }

        // -------------------- Condition 6 & 7: date validity ------------------
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/uuuu")
                .withResolverStyle(ResolverStyle.STRICT);
        LocalDate depDate;
        LocalDate retDate;
        try {
            depDate = LocalDate.parse(departureDate, formatter);
            retDate = LocalDate.parse(returnDate, formatter);
        } catch (DateTimeParseException e) {
            return false; // invalid date format or impossible date
        }

        if (depDate.isBefore(LocalDate.now())) {
            return false; // departure date cannot be in past
        }

        // -------------------- Condition 8: return after departure -------------
        if (retDate.isBefore(depDate)) {
            return false;
        }

        // -------------------- Condition 9: valid seating class ----------------
        List<String> validClasses = Arrays.asList("economy", "premium economy", "business", "first");
        if (!validClasses.contains(seatingClass)) {
            return false;
        }

        // -------------------- Condition 10: emergency rows --------------------
        if (emergencyRowSeating && !seatingClass.equals("economy")) {
            return false;
        }

        // -------------------- Condition 11: valid airports --------------------
        List<String> validAirports = Arrays.asList("syd", "mel", "lax", "cdg", "del", "pvg", "doh");
        if (!validAirports.contains(departureAirportCode)
                || !validAirports.contains(destinationAirportCode)
                || departureAirportCode.equals(destinationAirportCode)) {
            return false;
        }

        // -------------------- All validations passed --------------------------
        this.departureDate = departureDate;
        this.returnDate = returnDate;
        this.departureAirportCode = departureAirportCode;
        this.destinationAirportCode = destinationAirportCode;
        this.emergencyRowSeating = emergencyRowSeating;
        this.seatingClass = seatingClass;
        this.adultPassengerCount = adultPassengerCount;
        this.childPassengerCount = childPassengerCount;
        this.infantPassengerCount = infantPassengerCount;

        return true;
    }

    // -------------------------------------------------------------------------
    // Getters (optional, useful for JUnit tests)
    // -------------------------------------------------------------------------
    public String getDepartureDate() { return departureDate; }
    public String getReturnDate() { return returnDate; }
    public String getDepartureAirportCode() { return departureAirportCode; }
    public String getDestinationAirportCode() { return destinationAirportCode; }
    public boolean isEmergencyRowSeating() { return emergencyRowSeating; }
    public String getSeatingClass() { return seatingClass; }
    public int getAdultPassengerCount() { return adultPassengerCount; }
    public int getChildPassengerCount() { return childPassengerCount; }
    public int getInfantPassengerCount() { return infantPassengerCount; }
}
