package project.model;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class Misija {

    private int idMisije;
    private Planeta imePlanete;

    public Misija(int idMisije) {
        this.idMisije = idMisije;
    }

    public Misija(int idMisije, Planeta imePlanete) {
        this.idMisije = idMisije;
        this.imePlanete = imePlanete;
    }
}
