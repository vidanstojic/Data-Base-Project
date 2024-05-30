package project.model;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class PrevoznoSredstvo {

    private int idPrevoznogSredstva;
    private String imePrevoza;

    public PrevoznoSredstvo(int idPrevoznogSredstva, String imePrevoza) {
        this.idPrevoznogSredstva = idPrevoznogSredstva;
        this.imePrevoza = imePrevoza;
    }
}
