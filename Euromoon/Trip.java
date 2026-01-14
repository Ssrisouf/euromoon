package Euromoon;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Reis tussen twee stations op een bepaald tijdstip.
 */
public class Trip {

    private String from;
    private String to;
    private LocalDateTime departure;

    private Train train; // later gekoppeld
    private List<Ticket> tickets = new ArrayList<>();

    public Trip(String from, String to, LocalDateTime departure) {
        this.from = from;
        this.to = to;
        this.departure = departure;
    }

    public String getFrom() {
        return from;
    }

    public String getTo() {
        return to;
    }

    public LocalDateTime getDeparture() {
        return departure;
    }

    public Train getTrain() {
        return train;
    }

    public void setTrain(Train train) {
        this.train = train;
    }

    public List<Ticket> getTickets() {
        return tickets;
    }

    public void addTicket(Ticket ticket) {
        tickets.add(ticket);
    }

    @Override
    public String toString() {
        return from + " → " + to + " (" + departure + ")";
    }
}
