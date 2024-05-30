package project.model;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class StambeniObjekat {

    private int idStambenogObjekta;
    private String adresa;
    private Boolean zakupljen;
    private Planeta imePlaneteLokacijeObjekta;

    public StambeniObjekat(int idStambenogObjekta, String adresa, Planeta imePlaneteLokacijeObjekta) {
        this.idStambenogObjekta = idStambenogObjekta;
        this.adresa = adresa;
        this.imePlaneteLokacijeObjekta = imePlaneteLokacijeObjekta;
    }
}
