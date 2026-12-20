package sarana1ls;

public class Manikir extends Usluga {

    public Manikir(String naziv, double cena, int trajanje) {
        super(naziv, cena, trajanje);
    }

    @Override // POLIMORFIZAM
    public String prikaziUslugu() {
        return getNaziv() + " | Cena: " + getCena()
                + " RSD | Trajanje: " + getTrajanje() + " min";
    }
}
