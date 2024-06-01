package project.model;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class Planeta {
    private int idPlanete;
    private int udaljenostOdNajblizeZvezde;
    private int najviseZabelezenaTemp;
    private int najnizeZabelezenaTemp;
    private int procenatKiseonika;
    private int procenatGasa;
    private int maksimalnaVisina;
    private int brzinaOrbitiranja;
    private Misija misijePlanete;
    private String imePlanete;
    private Boolean nastanjiv;
    private String gasKojiJeRastvoriv;
    private int brojUmrlih;

    private String imeMisije;
    public Planeta(int idPlanete, int udaljenost, int najvisaTemp, int najnizaTemp, int procenatKiseonika, int procenatGasa, int maxVisina, int brzinaOrbitiranja, String imePlanete, String gasKojiJeRastvoriv, int brojUmrlih) {
        this.idPlanete = idPlanete;
        this.udaljenostOdNajblizeZvezde = udaljenost;
        this.najviseZabelezenaTemp = najvisaTemp;
        this.najnizeZabelezenaTemp = najnizaTemp;
        this.procenatKiseonika = procenatKiseonika;
        this.procenatGasa = procenatGasa;
        this.maksimalnaVisina = maxVisina;
        this.brzinaOrbitiranja = brzinaOrbitiranja;
        this.imePlanete = imePlanete;
        this.gasKojiJeRastvoriv = gasKojiJeRastvoriv;
        this.brojUmrlih = brojUmrlih;
    }
}
