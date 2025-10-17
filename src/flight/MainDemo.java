package flight;

public class MainDemo {
    public static void main(String[] args) {
        FlightSearch fs = new FlightSearch();

        boolean result = fs.runFlightSearch(
            "23/11/2025",  // departureDate
            "mel",         // departureAirportCode
            false,         // emergencyRowSeating
            "29/11/2025",  // returnDate
            "pvg",         // destinationAirportCode
            "economy",     // seatingClass
            2,             // adultPassengerCount
            1,             // childPassengerCount
            0              // infantPassengerCount
        );

        System.out.println("Result: " + result);
    }
}
