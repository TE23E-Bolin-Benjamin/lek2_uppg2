import java.util.ArrayList;

public class BilRegister {

    private ArrayList<Bil> bilar;

    public BilRegister(){
        this.bilar = new ArrayList<>();
    }

    public Bil hittaBil(String registreringnummer){
        int i = 0;

        while (i < bilar.size()) {
            Bil nuvarandeBil = bilar.get(i);

            if (nuvarandeBil.getRegistreringsnummer()
                    .equalsIgnoreCase(registreringnummer)) {
                return nuvarandeBil;
            }
            i++;
        }
        return null;
    }

    public void läggTillBil(Bil nyBil){
        if (hittaBil(nyBil.getRegistreringsnummer()) != null) {
            throw new IllegalArgumentException("Bilen finns redan i registret");
        }
        bilar.add(nyBil);
    }

    public void taBortBil(String registreringnummer){
        Bil bilAttTaBort = hittaBil(registreringnummer);

        if(bilAttTaBort == null){
           throw new IllegalArgumentException("Kunde inte hitta bilen"); 
        }
        bilar.remove(bilAttTaBort);
    }

    @Override
    public String toString(){
        if (bilar.isEmpty()) {
            return "Registret är tomt";
        }

        String resultat = "";
        int i = 0;

        while (i < bilar.size()){
            resultat += bilar.get(i).toString() + "\n";
            i++;
        }
        return resultat;
    }
}
