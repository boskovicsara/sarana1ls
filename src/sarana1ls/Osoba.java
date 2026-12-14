package sarana1ls;

public abstract class Osoba {

    private String ime;
    private String prezime;
    private String brojTelefona;

    public Osoba(String ime, String prezime, String brojTelefona) {
        setIme(ime);
        setPrezime(prezime);
        setBrojTelefona(brojTelefona);
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        if (ime == null || ime.trim().isEmpty()) {
            throw new IllegalArgumentException("Ime ne sme biti prazno!");
        }
        this.ime = ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public void setPrezime(String prezime) {
        if (prezime == null || prezime.trim().isEmpty()) {
            throw new IllegalArgumentException("Prezime ne sme biti prazno!");
        }
        this.prezime = prezime;
    }

    public String getBrojTelefona() {
        return brojTelefona;
    }

    public void setBrojTelefona(String brojTelefona) {
        if (brojTelefona == null ||
            !brojTelefona.matches("[0-9+ /-]{6,20}")) {
            throw new IllegalArgumentException("Unesite ispravan broj telefona!");
        }
        this.brojTelefona = brojTelefona;
    }

    public abstract String prikaziPodatke();
}
