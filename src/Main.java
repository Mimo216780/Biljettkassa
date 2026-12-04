public class Main {
    public static void main(String[] args) {
        System.out.println("BioBiljett");

        int age = 70;
        boolean member = true;

        String name = "";
        String ticketType = "";
        double priceBefore = 0.0;
        double priceAfter = 0.0;

        if (age < 18) {
            name = "Liam";
            ticketType = "Barnbiljett";
            priceBefore = 100.0;
            priceAfter = priceBefore - 20.0;
        } else if (age >= 70) {
            name = "Anna";
            ticketType = "Pensionärsbiljett";
            priceBefore = 120.0;
            priceAfter = priceBefore - 20.0;
        } else {
            name = "Simone";
            ticketType = "Vuxenbiljett";
            priceBefore = 170.50;
            priceAfter = priceBefore - 20.0;
        }

        System.out.println(ticketType + " - " + name + " (" + age + " år): Före rea " + priceBefore + " kr, Efter rea " + priceAfter + " kr");
    }
}

