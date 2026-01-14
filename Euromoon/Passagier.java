package Euromoon;

import java.time.LocalDate;

/**
 * Stelt een passagier voor.
 */
public class Passagier {

    private String voornaam;
    private String achternaam;
    private String rijksregister;
    private LocalDate geboortedatum;

    public Passagier(String voornaam, String achternaam, String rijksregister, LocalDate geboortedatum) {
        this.voornaam = voornaam;
        this.achternaam = achternaam;
        this.rijksregister = rijksregister;
        this.geboortedatum = geboortedatum;
    }

    public String getVoornaam() { return voornaam; }
    public String getAchternaam() { return achternaam; }
    public String getRijksregister() { return rijksregister; }
    public LocalDate getGeboortedatum() { return geboortedatum; }

    public String getVolledigeNaam() {
        return voornaam + " " + achternaam;
    }

    @Override
    public String toString() {
        return getVolledigeNaam() + " (RRN: " + rijksregister + ", DOB: " + geboortedatum + ")";
    }
}
