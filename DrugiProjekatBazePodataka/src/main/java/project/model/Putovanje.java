package project.model;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Getter
@Setter
public class Putovanje {

    private int idPutovanja;
    private Date vremePolaska;//kasnije sam video da postoji i java.sql klasa
    private Date vremeStizanja;
    private PrevoznoSredstvo prevoznoSredstvo;
    private List<StanovnikPlanete> putnici = new ArrayList<>();
    private RegistrovaniKorisnik registrovaniKorisnik;

    public Putovanje(int idPutovanja, Date vremePolaska, Date vremeStizanja, PrevoznoSredstvo prevoznoSredstvo, RegistrovaniKorisnik registrovaniKorisnik) {
        this.idPutovanja = idPutovanja;
        this.vremePolaska = vremePolaska;
        this.vremeStizanja = vremeStizanja;
        this.prevoznoSredstvo = prevoznoSredstvo;
        this.registrovaniKorisnik = registrovaniKorisnik;
    }
}
