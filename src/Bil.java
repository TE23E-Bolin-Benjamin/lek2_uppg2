public class Bil {

    private String registreringsnummer;
    private String märke;
    private String modell;
    private int årsmodell;

    public Bil(String registreringsnummer, String märke, String modell, int årsmodell) {
        this.registreringsnummer = registreringsnummer;
        this.märke = märke;
        this.modell = modell;
        this.årsmodell = årsmodell;
    }

    public String getRegistreringsnummer() {
        return registreringsnummer;
    }

    public String getMärke() {
        return märke;
    }

    public String getModell() {
        return modell;
    }

    public int getÅrsmodell() {
        return årsmodell;
    }

    @Override
    public String toString() {
        return registreringsnummer + " - " + märke + " " + modell + " (" + årsmodell + ")";
    }
}
