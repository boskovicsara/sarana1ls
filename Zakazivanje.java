package sarana1ls;

import java.time.LocalDate;
import java.time.LocalTime;

public interface Zakazivanje {

    void zakaziTermin(Klijent klijent, Usluga usluga,
                      LocalDate datum, LocalTime vreme);

    boolean daLiJeTerminSlobodan(LocalDate datum,
                                 LocalTime vreme, Usluga usluga);
}
