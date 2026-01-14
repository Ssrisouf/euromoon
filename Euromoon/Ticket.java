package Euromoon;

/**
 * Ticket voor een passagier op een specifieke reis.
 */
public class Ticket {

    private Passagier passagier;
    private Trip trip;
    private String travelClass; // "FIRST" of "SECOND"

    public Ticket(Passagier passagier, Trip trip, String travelClass) {
        this.passagier = passagier;
        this.trip = trip;
        this.travelClass = travelClass;
    }

    public Passagier getPassagier() {
        return passagier;
    }

    public Trip getTrip() {
        return trip;
    }

    public String getTravelClass() {
        return travelClass;
    }
}
