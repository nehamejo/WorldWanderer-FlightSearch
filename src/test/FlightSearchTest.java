package test;

import flight.FlightSearch;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FlightSearchTest {

    @Test
    public void testValidCase() {
        FlightSearch fs = new FlightSearch();
        boolean result = fs.runFlightSearch("23/11/2025", "mel", false,
                "30/11/2025", "pvg", "economy", 2, 1, 0);
        assertTrue(result);
    }

    @Test
    public void testTotalPassengersTooHigh() {
        FlightSearch fs = new FlightSearch();
        boolean result = fs.runFlightSearch("23/11/2025", "mel", false,
                "30/11/2025", "pvg", "economy", 5, 3, 2);
        assertFalse(result);
    }

    @Test
    public void testChildrenInFirstClass() {
        FlightSearch fs = new FlightSearch();
        boolean result = fs.runFlightSearch("23/11/2025", "mel", false,
                "30/11/2025", "pvg", "first", 1, 1, 0);
        assertFalse(result);
    }

    @Test
    public void testInfantInBusinessClass() {
        FlightSearch fs = new FlightSearch();
        boolean result = fs.runFlightSearch("23/11/2025", "mel", false,
                "30/11/2025", "pvg", "business", 1, 0, 1);
        assertFalse(result);
    }

    @Test
    public void testTooManyChildrenPerAdult() {
        FlightSearch fs = new FlightSearch();
        boolean result = fs.runFlightSearch("23/11/2025", "mel", false,
                "30/11/2025", "pvg", "economy", 1, 3, 0);
        assertFalse(result);
    }

    @Test
    public void testTooManyInfantsPerAdult() {
        FlightSearch fs = new FlightSearch();
        boolean result = fs.runFlightSearch("23/11/2025", "mel", false,
                "30/11/2025", "pvg", "economy", 1, 0, 2);
        assertFalse(result);
    }

    @Test
    public void testDepartureDateInPast() {
        FlightSearch fs = new FlightSearch();
        boolean result = fs.runFlightSearch("01/01/2024", "mel", false,
                "05/01/2024", "pvg", "economy", 1, 0, 0);
        assertFalse(result);
    }

    @Test
    public void testInvalidDateFormat() {
        FlightSearch fs = new FlightSearch();
        boolean result = fs.runFlightSearch("2025/11/23", "mel", false,
                "2025/11/29", "pvg", "economy", 1, 0, 0);
        assertFalse(result);
    }

    @Test
    public void testReturnBeforeDeparture() {
        FlightSearch fs = new FlightSearch();
        boolean result = fs.runFlightSearch("23/11/2025", "mel", false,
                "20/11/2025", "pvg", "economy", 1, 0, 0);
        assertFalse(result);
    }

    @Test
    public void testInvalidSeatingClass() {
        FlightSearch fs = new FlightSearch();
        boolean result = fs.runFlightSearch("23/11/2025", "mel", false,
                "30/11/2025", "pvg", "vip", 1, 0, 0);
        assertFalse(result);
    }

    @Test
    public void testEmergencyRowInBusinessClass() {
        FlightSearch fs = new FlightSearch();
        boolean result = fs.runFlightSearch("23/11/2025", "mel", true,
                "30/11/2025", "pvg", "business", 1, 0, 0);
        assertFalse(result);
    }

    @Test
    public void testInvalidAirportCodes() {
        FlightSearch fs = new FlightSearch();
        boolean result = fs.runFlightSearch("23/11/2025", "abc", false,
                "30/11/2025", "xyz", "economy", 1, 0, 0);
        assertFalse(result);
    }
}
