package project.model;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
@AllArgsConstructor
public class KupljeneKarte {
    int idPutovanja;
    String usernameKorisnikaTicket;
    int brojKupljenihKarata;
    LocalDate datumPutovanja;

}
