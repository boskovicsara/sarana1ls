package sarana1ls;

public class Klijent extends Osoba {

    public Klijent(String ime, String prezime, String brojTelefona) {
        super(ime, prezime, brojTelefona);
    }

    @Override
    public String prikaziPodatke() {
        return getIme() + " " + getPrezime()
                + " | " + getBrojTelefona();
    }
}
