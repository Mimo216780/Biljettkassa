public class Pensionar extends Biljett {

    public Pensionar(String namn, int alder, boolean medlem) {
        // Anropar super(...) med pensionärspris 120 kr
        super(namn, alder, 120.0, medlem);
    }

    @Override
    public String inpasseringsKontroll() {
        return "Pensionärsbiljett - " + getNamn() + " (" + getAlder() + " år): Före rea "
                + getGrundpris() + " kr, Efter rea " + getPrisEfterRea()
                + " kr | Villkor: Pensionärslegitimation kontrolleras, får gå före i kön.";
    }
}