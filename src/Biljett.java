public abstract class Biljett {
    // Statisk räknare och konstanter för regeln (0–50 %)
    private static int antalBiljetter = 0;
    public static final double MIN_RABATT = 0.0;
    public static final double MAX_RABATT = 50.0;

    // Alla fält är private (inkapsling)
    // final-fält som får sitt värde i konstruktorn
    private final int biljettNummer;
    private String namn;
    private int alder;
    private double grundpris;
    private double rabattProcent;
    private boolean medlem;

    public Biljett(String namn, int alder, double grundpris, boolean medlem) {
        this.namn = namn;
        this.alder = alder;
        this.grundpris = grundpris;
        this.medlem = medlem;
        this.rabattProcent = 20.0; // Standardrea 20 %
        antalBiljetter++;
        this.biljettNummer = antalBiljetter;
    }

    // Abstrakt metod som subklasserna skriver egna versioner av
    public abstract String inpasseringsKontroll();

    // Getters
    public int getBiljettNummer() {
        return biljettNummer;
    }

    public String getNamn() {
        return namn;
    }

    public int getAlder() {
        return alder;
    }

    public double getGrundpris() {
        return grundpris;
    }

    public double getRabattProcent() {
        return rabattProcent;
    }

    public boolean isMedlem() {
        return medlem;
    }

    public static int getAntalBiljetter() {
        return antalBiljetter;
    }

    // Regel: rabatten måste ligga mellan 0 och 50 %
    public void setRabattProcent(double nyRabatt) {
        if (nyRabatt >= MIN_RABATT && nyRabatt <= MAX_RABATT) {
            this.rabattProcent = nyRabatt;
        } else {
            System.out.println("Fel: Kan inte sätta rabatten till " + nyRabatt
                    + " %. Rabatten måste ligga mellan 0 och 50 %. Rabatten är fortfarande "
                    + this.rabattProcent + " %.");
        }
    }

    // Räknar ut priset efter rea + eventuell medlemsrabatt (-10 kr som i din kod)
    public double getPrisEfterRea() {
        double prisEfterRea = grundpris * (1.0 - (rabattProcent / 100.0));
        if (medlem) {
            prisEfterRea = prisEfterRea - 10.0;
        }
        return prisEfterRea;
    }
}