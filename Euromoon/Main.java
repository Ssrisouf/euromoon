package Euromoon;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<Passagier> passagiers = new ArrayList<>();
        List<Trip> trips = new ArrayList<>();

        while (true) {
            System.out.println("1) Registreer passagier");
            System.out.println("2) Maak reis aan");
            System.out.println("3) Koppel trein aan reis");
            System.out.println("4) Verkoop ticket");
            System.out.println("5) Print boardinglijst (txt)");
            System.out.println("0) Stop");
            System.out.print("Keuze: ");

            String keuze = sc.nextLine().trim();

            if (keuze.equals("0")) {
                System.out.println("Tot ziens!");
                break;
            }

            // 1) PASSAGIER
            if (keuze.equals("1")) {
                System.out.print("Voornaam: ");
                String voornaam = sc.nextLine();

                System.out.print("Achternaam: ");
                String achternaam = sc.nextLine();

                String rrn;
                while (true) {
                    System.out.print("Rijksregisternummer (bv 04.01.06-275.36): ");
                    rrn = sc.nextLine().trim();
                    if (rrn.matches("\\d{2}\\.\\d{2}\\.\\d{2}-\\d{3}\\.\\d{2}")) break;
                    System.out.println("Foute invoer. Voorbeeld: 04.01.06-275.36");
                }

                LocalDate geboortedatum;
                while (true) {
                    try {
                        System.out.print("Geboortedatum (YYYY-MM-DD): ");
                        geboortedatum = LocalDate.parse(sc.nextLine().trim());
                        break;
                    } catch (Exception e) {
                        System.out.println("Foute invoer. Voorbeeld: 2003-12-25");
                    }
                }

                Passagier p = new Passagier(voornaam, achternaam, rrn, geboortedatum);
                passagiers.add(p);
                System.out.println("Passagier geregistreerd: " + p);
            }

            // 2) REIS
            if (keuze.equals("2")) {
                System.out.print("Vertrekstation: ");
                String from = sc.nextLine();

                System.out.print("Aankomststation: ");
                String to = sc.nextLine();

                LocalDateTime vertrek;
                while (true) {
                    System.out.print("Vertrektijd (bv 2026-03-05T12:30): ");
                    try {
                        vertrek = LocalDateTime.parse(sc.nextLine().trim());
                        break;
                    } catch (Exception e) {
                        System.out.println("Foute invoer. Voorbeeld: 2026-03-05T12:30");
                    }
                }

                Trip trip = new Trip(from, to, vertrek);
                trips.add(trip);
                System.out.println("Reis aangemaakt: " + trip);
            }

            // 3) TREIN KOPPELEN
            if (keuze.equals("3")) {
                if (trips.isEmpty()) {
                    System.out.println("Geen reizen. Maak eerst een reis aan (optie 2).");
                    System.out.println();
                    continue;
                }

                int tripIndex = chooseTrip(sc, trips);
                Trip trip = trips.get(tripIndex);

                System.out.print("Locomotief type (Class 373 of Class 374): ");
                String locoType = sc.nextLine().trim();

                Train train = new Train(locoType);
                trip.setTrain(train);

                System.out.println("Trein gekoppeld aan reis: " + trip);
                System.out.println("Trein: " + train);
            }

            // 4) TICKET VERKOPEN
            if (keuze.equals("4")) {
                if (passagiers.isEmpty()) {
                    System.out.println("Geen passagiers. Registreer eerst (optie 1).");
                    System.out.println();
                    continue;
                }
                if (trips.isEmpty()) {
                    System.out.println("Geen reizen. Maak eerst een reis aan (optie 2).");
                    System.out.println();
                    continue;
                }

                int tripIndex = chooseTrip(sc, trips);
                Trip trip = trips.get(tripIndex);

                if (trip.getTrain() == null) {
                    System.out.println("Geen trein gekoppeld aan deze reis. Gebruik optie 3.");
                    System.out.println();
                    continue;
                }

                int passagierIndex = choosePassagier(sc, passagiers);
                Passagier passagier = passagiers.get(passagierIndex);

                int cls = readInt(sc, "Kies klasse (1 = FIRST, 2 = SECOND): ", 1, 2);
                String travelClass = (cls == 1) ? "FIRST" : "SECOND";

                Ticket ticket = new Ticket(passagier, trip, travelClass);
                trip.addTicket(ticket);

                System.out.println("Ticket verkocht aan: " + passagier + " | Klasse: " + travelClass);
            }

            // 5) BOARDINGLIJST
            if (keuze.equals("5")) {
                if (trips.isEmpty()) {
                    System.out.println("Geen reizen. Maak eerst een reis aan (optie 2).");
                    System.out.println();
                    continue;
                }

                int tripIndex = chooseTrip(sc, trips);
                Trip trip = trips.get(tripIndex);

                if (trip.getTrain() == null) {
                    System.out.println("Geen trein gekoppeld. Gebruik optie 3.");
                    System.out.println();
                    continue;
                }

                String fileName = trip.getFrom() + "_" + trip.getTo() + "_" + trip.getDeparture().toString();
                fileName = fileName.replace(":", "-");
                fileName = fileName + ".txt";

                try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName, false))) {
                    bw.write("===== EUROMOON BOARDINGLIJST =====");
                    bw.newLine();
                    bw.write("Vertrek:  " + trip.getFrom());
                    bw.newLine();
                    bw.write("Aankomst: " + trip.getTo());
                    bw.newLine();
                    bw.write("Datum:    " + trip.getDeparture());
                    bw.newLine();
                    bw.write("Trein:    " + trip.getTrain());
                    bw.newLine();
                    bw.newLine();

                    bw.write("----- Passagiers -----");
                    bw.newLine();

                    if (trip.getTickets().isEmpty()) {
                        bw.write("Geen passagiers: er zijn geen tickets verkocht voor deze reis.");
                        bw.newLine();
                    } else {
                        for (Ticket t : trip.getTickets()) {
                            bw.write(t.getPassagier() + " | " + t.getTravelClass());
                            bw.newLine();
                        }
                    }

                    System.out.println("Boardinglijst opgeslagen: " + fileName);
                } catch (Exception e) {
                    System.out.println("Fout bij schrijven bestand: " + e.getMessage());
                }
            }

            System.out.println();
        }

        sc.close();
    }

    // ---------- helpers ----------

    private static int chooseTrip(Scanner sc, List<Trip> trips) {
        System.out.println("REIZEN:");
        for (int i = 0; i < trips.size(); i++) {
            System.out.println((i + 1) + ") " + trips.get(i));
        }
        return readInt(sc, "Kies reisnummer: ", 1, trips.size()) - 1;
    }

    private static int choosePassagier(Scanner sc, List<Passagier> passagiers) {
        System.out.println("PASSAGIERS:");
        for (int i = 0; i < passagiers.size(); i++) {
            System.out.println((i + 1) + ") " + passagiers.get(i));
        }
        return readInt(sc, "Kies passagiernummer: ", 1, passagiers.size()) - 1;
    }

    private static int readInt(Scanner sc, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value < min || value > max) {
                    if (min == max) System.out.println("Foute invoer. Voorbeeld: " + min);
                    else System.out.println("Foute invoer. Kies tussen " + min + " en " + max + ".");
                } else {
                    return value;
                }
            } catch (Exception e) {
                System.out.println("Foute invoer. Geef een getal.");
            }
        }
    }
}
