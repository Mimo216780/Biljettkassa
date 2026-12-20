public class Barn extends Biljett {

    public Barn(String namn, int alder, boolean medlem) {
        // Anropar super(...) med barnpris 100 kr
        super(namn, alder, 100.0, medlem);
    }

    @Override
    public String inpasseringsKontroll() {
        return "Barnbiljett - " + getNamn() + " (" + getAlder() + " år): Före rea "
                + getGrundpris() + " kr, Efter rea " + getPrisEfterRea()
                + " kr | Villkor: Måste ha sällskap av en vuxen vid inpassering.";
    }
}