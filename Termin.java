package sarana1ls;

import java.time.LocalDate;
import java.time.LocalTime;

public class Termin {

    private Klijent klijent;
    private Usluga usluga;
    private LocalDate datum;
    private LocalTime vreme;
    private boolean zakazan;

    public Termin(Klijent klijent, Usluga usluga,
                  LocalDate datum, LocalTime vreme) {

        setKlijent(klijent);
        setUsluga(usluga);
        setDatum(datum);
        setVreme(vreme);

        this.zakazan = false;
    }

    public Klijent getKlijent() {
        return klijent;
    }

    public void setKlijent(Klijent klijent) {
        if (klijent == null) {
            throw new IllegalArgumentException("Klijent nije izabran!");
        }
        this.klijent = klijent;
    }

    public Usluga getUsluga() {
        return usluga;
    }

    public void setUsluga(Usluga usluga) {
        if (usluga == null) {
            throw new IllegalArgumentException("Usluga nije izabrana!");
        }
        this.usluga = usluga;
    }

    public LocalDate getDatum() {
        return datum;
    }

    public void setDatum(LocalDate datum) {
        if (datum == null || datum.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Datum nije ispravan!");
        }
        this.datum = datum;
    }

    public LocalTime getVreme() {
        return vreme;
    }

    public void setVreme(LocalTime vreme) {
        if (vreme == null) {
            throw new IllegalArgumentException("Vreme nije izabrano!");
        }
        this.vreme = vreme;
    }

    public boolean isZakazan() {
        return zakazan;
    }

    public void setZakazan(boolean zakazan) {
        this.zakazan = zakazan;
    }

    @Override
    public String toString() {
        return datum + " | " + vreme + " | "
                + klijent.getIme() + " " + klijent.getPrezime()
                + " | " + usluga.getNaziv();
    }
}
