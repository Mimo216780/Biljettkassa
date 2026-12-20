public class Vuxen extends Biljett {

    public Vuxen(String namn, int alder, boolean medlem) {
        // Anropar super(...) med vuxenpris 170.50 kr
        super(namn, alder, 170.50, medlem);
    }

    @Override
    public String inpasseringsKontroll() {
        return "Vuxenbiljett - " + getNamn() + " (" + getAlder() + " år): Före rea "
                + getGrundpris() + " kr, Efter rea " + getPrisEfterRea()
                + " kr | Villkor: Giltig legitimation krävs, välkommen in.";
    }
}