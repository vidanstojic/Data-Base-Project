package project.model;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class Planeta {
    private int idPlanete;
    private int udaljenost;
    private int najvisaTemp;
    private int najnizaTemp;
    private int procenatKiseonika;
    private int procenatGasa;
    private int maxVisina;
    private int brzinaOrbitiranja;
    private Misija misijePlanete;
    private int brojUmrlih;
    private String imePlanete;
    private Boolean nastanjiv;
    private String gasKojiJeRastvoriv;

    public Planeta(int idPlanete, int udaljenost, int najvisaTemp, int najnizaTemp, int procenatKiseonika, int procenatGasa, int maxVisina, int brzinaOrbitiranja, String imePlanete, String gasKojiJeRastvoriv) {
        this.idPlanete = idPlanete;
        this.udaljenost = udaljenost;
        this.najvisaTemp = najvisaTemp;
        this.najnizaTemp = najnizaTemp;
        this.procenatKiseonika = procenatKiseonika;
        this.procenatGasa = procenatGasa;
        this.maxVisina = maxVisina;
        this.brzinaOrbitiranja = brzinaOrbitiranja;
        this.imePlanete = imePlanete;
        this.gasKojiJeRastvoriv = gasKojiJeRastvoriv;
    }
}
