interface Reservation {
    Reservation clone();
    void showReservation();
}

class FlightReservation implements Reservation {
    private String passengerName;
    private String passportNumber;
    private String origin;
    private String destination;
    private String date;
    private String flightNumber;
    private String seatType;
    private String specialMeal;
    private boolean extraLuggage;
    private boolean travelInsurance;

    public void setPassengerName(String name)         { this.passengerName = name; }
    public void setPassportNumber(String passport)    { this.passportNumber = passport; }
    public void setOrigin(String origin)              { this.origin = origin; }
    public void setDestination(String destination)    { this.destination = destination; }
    public void setDate(String date)                  { this.date = date; }
    public void setFlightNumber(String flight)        { this.flightNumber = flight; }
    public void setSeatType(String seat)              { this.seatType = seat; }
    public void setSpecialMeal(String meal)           { this.specialMeal = meal; }
    public void setExtraLuggage(boolean luggage)      { this.extraLuggage = luggage; }
    public void setTravelInsurance(boolean insurance) { this.travelInsurance = insurance; }

    public String getDate()         { return date; }
    public String getFlightNumber() { return flightNumber; }

    @Override
    public Reservation clone() {
        FlightReservation copy = new FlightReservation();
        copy.passengerName   = this.passengerName;
        copy.passportNumber  = this.passportNumber;
        copy.origin          = this.origin;
        copy.destination     = this.destination;
        copy.date            = this.date;
        copy.flightNumber    = this.flightNumber;
        copy.seatType        = this.seatType;
        copy.specialMeal     = this.specialMeal;
        copy.extraLuggage    = this.extraLuggage;
        copy.travelInsurance = this.travelInsurance;
        return copy;
    }

    @Override
    public void showReservation() {
        System.out.println("==========================================");
        System.out.println("         FLIGHT RESERVATION");
        System.out.println("==========================================");
        System.out.println("Passenger    : " + passengerName);
        System.out.println("Passport     : " + passportNumber);
        System.out.println("Route        : " + origin + " -> " + destination);
        System.out.println("Date         : " + date);
        System.out.println("Flight       : " + flightNumber);
        System.out.println("Seat         : " + seatType);
        System.out.println("Meal         : " + (specialMeal != null ? specialMeal : "Standard"));
        System.out.println("Extra Luggage: " + (extraLuggage    ? "Yes" : "No"));
        System.out.println("Insurance    : " + (travelInsurance ? "Yes" : "No"));
        System.out.println("==========================================\n");
    }
}

interface ReservationBuilder {
    void buildPassenger();
    void buildRoute();
    void buildSeat();
    void buildServices();
    FlightReservation getReservation();
}

class ExecutiveReservationBuilder implements ReservationBuilder {
    private FlightReservation reservation = new FlightReservation();

    public ExecutiveReservationBuilder(String name, String passport,
                                       String origin, String destination,
                                       String date, String flight) {
        reservation.setPassengerName(name);
        reservation.setPassportNumber(passport);
        reservation.setOrigin(origin);
        reservation.setDestination(destination);
        reservation.setDate(date);
        reservation.setFlightNumber(flight);
    }

    @Override
    public void buildPassenger() {
        System.out.println("[Builder] Setting up VIP passenger data...");
    }

    @Override
    public void buildRoute() {
        System.out.println("[Builder] Assigning priority route...");
    }

    @Override
    public void buildSeat() {
        reservation.setSeatType("Executive - Window Bed Seat");
        System.out.println("[Builder] Premium executive seat assigned.");
    }

    @Override
    public void buildServices() {
        reservation.setSpecialMeal("Vegetarian Gourmet Menu");
        reservation.setExtraLuggage(true);
        reservation.setTravelInsurance(true);
        System.out.println("[Builder] Premium services assigned.");
    }

    @Override
    public FlightReservation getReservation() {
        return reservation;
    }
}

class ReservationDirector {
    private ReservationBuilder builder;

    public ReservationDirector(ReservationBuilder builder) {
        this.builder = builder;
    }

    public void buildReservation() {
        builder.buildPassenger();
        builder.buildRoute();
        builder.buildSeat();
        builder.buildServices();
    }
}

public class Main {

    public static void main(String[] args) {

        System.out.println("=== BUILDER PATTERN ===\n");

        ReservationBuilder builder = new ExecutiveReservationBuilder(
                "Johan", "CD789012",
                "Bogota", "Cartagena",
                "2026-03-15", "AV-305"
        );
        ReservationDirector director = new ReservationDirector(builder);
        director.buildReservation();
        FlightReservation originalReservation = builder.getReservation();
        System.out.println();
        originalReservation.showReservation();

        System.out.println("=== PROTOTYPE PATTERN ===\n");

        FlightReservation clonedReservation = (FlightReservation) originalReservation.clone();
        clonedReservation.setDate("2026-04-20");
        clonedReservation.setFlightNumber("AV-310");

        System.out.println("--- Original Reservation ---");
        originalReservation.showReservation();

        System.out.println("Original date : " + originalReservation.getDate());
        System.out.println("Cloned date   : " + clonedReservation.getDate());
        System.out.println("\n>>> Independent objects. Prototype Pattern successful!");
    }
}