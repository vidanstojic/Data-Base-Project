package project.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.sql.Time;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class Putovanje {

    private int idPutovanja;
    private Time vremePolaska;
    private Time vremeStizanja;
    private String prevoznoSredstvo;
    private String planetaPutovanja;

}
