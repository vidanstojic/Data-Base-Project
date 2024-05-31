package project.model;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class StambeniObjekat {

    private int idObjekta;
    private String adresaObjekta;
    private int zakupljen;
    private String imePlaneteLokacijeObjekta;

    public StambeniObjekat(int idStambenogObjekta, String adresa, int zakupljen,String imePlaneteLokacijeObjekta) {
        this.idObjekta = idStambenogObjekta;
        this.adresaObjekta = adresa;
        this.zakupljen = zakupljen;
        this.imePlaneteLokacijeObjekta = imePlaneteLokacijeObjekta;
    }
}
