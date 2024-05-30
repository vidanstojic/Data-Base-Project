package project.model;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class RegistrovaniKorisnik {

    private int idKorisnika;
    private String imeKorisnika;
    private String usernameKorisnika;
    private String prezimeKorisnika;
    private String passwordKorisnika;
    private Date datumRodjenja;
    private Date datumSmrti;

    public RegistrovaniKorisnik(int idKorisnika, String imeKorisnika, String usernameKorisnika, String prezimeKorisnika, String passwordKorisnika, Date datumRodjenja) {
        this.idKorisnika = idKorisnika;
        this.imeKorisnika = imeKorisnika;
        this.usernameKorisnika = usernameKorisnika;
        this.prezimeKorisnika = prezimeKorisnika;
        this.passwordKorisnika = passwordKorisnika;
        this.datumRodjenja = datumRodjenja;
    }
}
