package sarana1ls;

import java.util.ArrayList;
import java.time.LocalDate;
import java.time.LocalTime;

public class Salon implements Zakazivanje {

    private String naziv;
    private ArrayList<Usluga> usluge; //PITALA MILICA STA ZNACI
    private ArrayList<Termin> termini;

    public Salon(String naziv) {
        setNaziv(naziv);

        usluge = new ArrayList<>();
        termini = new ArrayList<>();

        dodajUsluge();
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        if (naziv == null || naziv.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Naziv salona nije ispravan!");
        }

        this.naziv = naziv;
    }

    public ArrayList<Usluga> getUsluge() {
        return new ArrayList<>(usluge);
    }

    public ArrayList<Termin> getTermini() {
        return new ArrayList<>(termini);
    }

    private void dodajUsluge() {

        usluge.add(new Manikir(
                "Klasičan manikir", 1000, 45));

        usluge.add(new Manikir(
                "Gel lak", 1800, 90));

        usluge.add(new Manikir(
                "Izlivanje noktiju", 3000, 150));

        usluge.add(new Manikir(
                "Korekcija noktiju", 2200, 120));

        usluge.add(new Manikir(
                "Nadogradnja noktiju", 2800, 150));
    }

    public void dodajUslugu(Usluga usluga) {

        if (usluga == null) {
            throw new IllegalArgumentException(
                    "Usluga ne sme biti prazna!");
        }

        usluge.add(usluga);
    }

    @Override
    public boolean daLiJeTerminSlobodan(
            LocalDate datum,
            LocalTime vreme,
            Usluga usluga) {

        if (datum == null || vreme == null || usluga == null) {
            return false;
        }

        if (datum.isBefore(LocalDate.now())) {
            return false;
        }

        int pocetakNovog = vreme.toSecondOfDay() / 60;
        int krajNovog = pocetakNovog + usluga.getTrajanje();

        if (pocetakNovog < 9 * 60 || krajNovog > 18 * 60) {
            return false;
        }

        for (Termin postojeci : termini) {

            if (postojeci.getDatum().equals(datum)) {

                int pocetakPostojeceg =
                        postojeci.getVreme().toSecondOfDay() / 60;

                int krajPostojeceg =
                        pocetakPostojeceg
                        + postojeci.getUsluga().getTrajanje();

                if (pocetakNovog < krajPostojeceg &&
                    pocetakPostojeceg < krajNovog) {

                    return false;
                }
            }
        }

        return true;
    }

    @Override
    public void zakaziTermin(
            Klijent klijent,
            Usluga usluga,
            LocalDate datum,
            LocalTime vreme) {

        if (klijent == null || usluga == null ||
            datum == null || vreme == null) {

            throw new IllegalArgumentException(
                    "Svi podaci moraju biti uneti!");
        }

        if (!usluge.contains(usluga)) {
            throw new IllegalArgumentException(
                    "Izabrana usluga ne postoji u salonu!");
        }

        if (!daLiJeTerminSlobodan(datum, vreme, usluga)) {
            throw new IllegalArgumentException(
                    "Izabrani termin nije dostupan!");
        }

        Termin noviTermin = new Termin(
                klijent,
                usluga,
                datum,
                vreme
        );

        noviTermin.setZakazan(true);

        termini.add(noviTermin);
    }

    public void prikaziTermine() {

        if (termini.isEmpty()) {
            System.out.println(
                    "Trenutno nema zakazanih termina.");
            return;
        }

        for (Termin termin : termini) {
            System.out.println(termin);
        }
    }

    public void prikaziUsluge() {

        for (Usluga usluga : usluge) {
            System.out.println(usluga.prikaziUslugu());
        }
    }
}