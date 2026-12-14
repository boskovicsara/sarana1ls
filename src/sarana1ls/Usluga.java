package sarana1ls;

public abstract class Usluga {

    private String naziv;
    private double cena;
    private int trajanje;

    public Usluga(String naziv, double cena, int trajanje) {
        setNaziv(naziv);
        setCena(cena);
        setTrajanje(trajanje);
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        if (naziv == null || naziv.trim().isEmpty()) {
            throw new IllegalArgumentException("Naziv ne sme biti prazan!");
        }
        this.naziv = naziv;
    }

    public double getCena() {
        return cena;
    }

    public void setCena(double cena) {
        if (cena < 0) {
            throw new IllegalArgumentException("Cena ne može biti negativna!");
        }
        this.cena = cena;
    }

    public int getTrajanje() {
        return trajanje;
    }

    public void setTrajanje(int trajanje) {
        if (trajanje <= 0) {
            throw new IllegalArgumentException("Trajanje mora biti veće od nule!");
        }
        this.trajanje = trajanje;
    }

    public abstract String prikaziUslugu();

    @Override
    public String toString() {
        return naziv + " - " + cena + " RSD (" + trajanje + " min)";
    }
}
