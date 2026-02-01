public class App {
    public static void main(String[] args) {
        BilRegister register = new BilRegister();

        // Lägg till bilar [cite: 105-106]
        register.läggTillBil(new Bil("ABC123", "Volvo", "XC90", 2019));
        register.läggTillBil(new Bil("XYZ789", "Saab", "9-5", 2010));

        // Visa alla [cite: 109]
        System.out.println("Bilar i registret:\n" + register.toString());

        // Testa att hitta en specifik bil [cite: 115-116]
        Bil hittad = register.hittaBil("ABC123");
        if (hittad != null) {
            System.out.println("Vi hittade: " + hittad.getMärke());
        }

        // Testa felhantering [cite: 118-122]
        try {
            register.läggTillBil(new Bil("ABC123", "Audi", "A4", 2020));
        } catch (IllegalArgumentException e) {
            System.out.println("Fel: " + e.getMessage());
        }
    }

}
