package Euromoon;

/**
 * Trein met locomotief type, max wagons en capaciteit.
 */
public class Train {

    private String locomotiefType;   // "373" of "374"
    private int maxWagons;

    private int eersteKlassePlaatsen;
    private int tweedeKlassePlaatsen;

    public Train(String locomotiefType) {
        this.locomotiefType = locomotiefType;

        // volgens opdracht: Class 373 -> 12 wagons, Class 374 -> 14 wagons
        if (locomotiefType.equals("373")) {
            this.maxWagons = 12;
            this.eersteKlassePlaatsen = 20;
            this.tweedeKlassePlaatsen = 60;
        } else { // 374
            this.maxWagons = 14;
            this.eersteKlassePlaatsen = 30;
            this.tweedeKlassePlaatsen = 70;
        }
    }

    public String getLocomotiefType() {
        return locomotiefType;
    }

    public int getMaxWagons() {
        return maxWagons;
    }

    public int getEersteKlassePlaatsen() {
        return eersteKlassePlaatsen;
    }

    public int getTweedeKlassePlaatsen() {
        return tweedeKlassePlaatsen;
    }

    public void bezetEersteKlasse() {
        eersteKlassePlaatsen--;
    }

    public void bezetTweedeKlasse() {
        tweedeKlassePlaatsen--;
    }
}
