package project.model;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter @Setter
public class StanovnikPlanete {


    private int idPStanovnika;
    private String imeStanovnika;
    private String prezimeStanovnika;
    private String imePlaneteNaKojojZivi;
    private Date datumRodjenja;
    private Date datumSmrti;

    public StanovnikPlanete(int idPStanovnika, String imeStanovnika, String prezimeStanovnika, String imePlaneteNaKojojZivi, Date datumRodjenja) {
        this.idPStanovnika = idPStanovnika;
        this.imeStanovnika = imeStanovnika;
        this.prezimeStanovnika = prezimeStanovnika;
        this.imePlaneteNaKojojZivi = imePlaneteNaKojojZivi;
        this.datumRodjenja = datumRodjenja;
    }
}
