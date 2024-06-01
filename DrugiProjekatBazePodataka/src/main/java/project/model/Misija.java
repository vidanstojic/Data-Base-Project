package project.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
@AllArgsConstructor
public class Misija {

    private int idMisije;
    private String imePlanete;
    private int nastanjivaPlaneta;
    private String imeMisije;

    public Misija(int idMisije) {
        this.idMisije = idMisije;
    }


}
