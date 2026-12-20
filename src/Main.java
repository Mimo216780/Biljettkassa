public class Main {

    // Polymorfism: samma metod tar superklassen Biljett som parameter
    public static void visaBiljett(Biljett biljett) {
        System.out.println(biljett.inpasseringsKontroll());
    }

    public static void main(String[] args) {
        System.out.println("BioBiljett");

        // Objekten från din kod: Liam (barn), Simone (vuxen), Ingrid (pensionär)
        Barn liam = new Barn("Liam", 15, true);
        Vuxen simone = new Vuxen("Simone", 30, true);
        Pensionar ingrid = new Pensionar("Anna", 70, true);

        // For-loop som går igenom alla biljetter
        Biljett[] biljetter = { liam, simone, ingrid };
        for (int i = 0; i < biljetter.length; i++) {
            visaBiljett(biljetter[i]);
        }

        // Test av regeln: försöker sätta felaktig rabatt (75%)
        System.out.println("\n--- Test av rabattregeln ---");
        simone.setRabattProcent(75.0);
        System.out.println("Kontroll efter felaktigt värde: Simons rabatt är fortfarande "
                + simone.getRabattProcent() + " %.");

        // Visar räknaren och konstanten
        System.out.println("Antal biljetter: " + Biljett.getAntalBiljetter());
        System.out.println("Maximal rabatt: " + Biljett.MAX_RABATT + " %");
    }
}