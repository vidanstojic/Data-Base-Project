package project.model.utility;

import lombok.Getter;
import project.model.*;
import project.model.base.Server;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

@Getter

public class JDBCUtils {
    public static Connection connection = null;
    private final List<Planeta> naseljivePlanete = new ArrayList<>();
    public static void connect() {
        Properties properties = new Properties();
        properties.put("user", "root");
        properties.put("password", "");
        try {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/zus", properties);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    public static void insertIntoUser(String name, String surname, LocalDate dateOfBirth, String username, String password){
        String query = "INSERT INTO registrovaniKorisnici (usernameKorisnika, passwordKorisnika, imeKorisnika, prezimeKorisnika, datumRodjenja) " +
                "VALUES (?, ?, ?, ?, STR_TO_DATE(?, '%m/%d/%Y'))";
        try {
            PreparedStatement statement = connection.prepareStatement(query);
            connection.setAutoCommit(false);
            statement.setString(1, username);
            statement.setString(2, password);
            statement.setString(3, name);
            statement.setString(4, surname);
            statement.setString(5,
                    dateOfBirth.getMonthValue() + "/" +
                            dateOfBirth.getDayOfMonth() + "/" + dateOfBirth.getYear());
            int rowsAffected = statement.executeUpdate();
            System.out.println(rowsAffected + " row(s) inserted.");
            connection.commit();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static boolean checkUsers(String username, String password, boolean fromLogin){

        if(fromLogin){
            String query = "SELECT COUNT(*) FROM registrovaniKorisnici WHERE usernameKorisnika = ? AND passwordKorisnika = ?";
            try (PreparedStatement statement = connection.prepareStatement(query)) {
                statement.setString(1, username);
                statement.setString(2, password);
                try (ResultSet resultSet = statement.executeQuery()) {
                    if (resultSet.next()) {
                        int count = resultSet.getInt(1);
                        return count > 0;
                    }
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
            return false;
        }
        else{
            String query = "SELECT COUNT(*) FROM registrovaniKorisnici WHERE usernameKorisnika = ?";
            try (PreparedStatement statement = connection.prepareStatement(query)) {
                statement.setString(1, username);
                try (ResultSet resultSet = statement.executeQuery()) {
                    if (resultSet.next()) {
                        int count = resultSet.getInt(1);
                        return count > 0;
                    }
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
            return false;
        }

    }



    public static void addNastanjivFlag() {

        String updateMisijeQuery =
                "UPDATE Misije m " +
                        "JOIN Planete p ON m.imePlanete = p.imePlanete " +
                        "SET m.nastanjivaPlaneta = CASE " +
                        "WHEN p.najnizeZabelezenaTemp BETWEEN 150 AND 250 " +
                        "AND p.najviseZabelezenaTemp BETWEEN 250 AND 350 " +
                        "AND p.udaljenostOdNajblizeZvezde BETWEEN 100 AND 200 " +
                        "AND (p.najviseZabelezenaTemp - p.najnizeZabelezenaTemp) <= 120 " +
                        "AND p.procenatKiseonika BETWEEN 15 AND 25 " +
                        "AND (p.procenatKiseonika + p.procenatGasa) BETWEEN 90 AND 99 " +
                        "AND p.maksimalnaVisina >= 1000 " +
                        "AND p.brzinaOrbitiranja BETWEEN 25 AND 35 " +
                        "AND p.brojUmrlih BETWEEN 0 AND 20 " +
                        "THEN 1 " +
                        "ELSE 0 " +
                        "END";

        try (PreparedStatement updateMisijeStmt = connection.prepareStatement(updateMisijeQuery)) {
            int rowsAffected = updateMisijeStmt.executeUpdate();
            System.out.println(rowsAffected + " row(s) updated.");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public static List<Planeta> addPlanets() {
        List <Planeta> planetaList = new ArrayList<>();
        String query = "SELECT * FROM Planete p JOIN Misije m WHERE m.nastanjivaPlaneta = 1 AND p.imePlanete = m.imePlanete";
        try {
            PreparedStatement stmt = connection.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                int flag = 0;
                String planetaime = rs.getString("imePlanete");

                for (Planeta p: planetaList) {
                    if(planetaime.equals(p.getImePlanete())){
                        flag = 1;
                        break;
                    }
                }
                if(flag == 1)
                    continue;

                int idPlanete = rs.getInt("idPlanete");
                int udaljenost = rs.getInt("udaljenostOdNajblizeZvezde");
                int najvisaTemp = rs.getInt("najviseZabelezenaTemp");
                int najnizaTemp = rs.getInt("najnizeZabelezenaTemp");
                int procenatKiseonika = rs.getInt("procenatKiseonika");
                int procenatGasa = rs.getInt("procenatGasa");
                int maxVisina = rs.getInt("maksimalnaVisina");
                int brzinaOrbitiranja = rs.getInt("brzinaOrbitiranja");
                String gasKojiJeRastvoriv = rs.getString("gasKojiJeRastvoriv");
                int brojUmrlih = rs.getInt("brojUmrlih");
                Planeta planeta = new Planeta(idPlanete, udaljenost, najvisaTemp, najnizaTemp, procenatKiseonika,procenatGasa, maxVisina, brzinaOrbitiranja, planetaime, gasKojiJeRastvoriv, brojUmrlih);
                planetaList.add(planeta);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return planetaList;
    }

    public static List<Misija> dodajmisije(String imePlanete){
        List <Misija> listaMisija = new ArrayList<>();
        String query = "SELECT * FROM Misije WHERE imePlanete = ?    ";
        try {
            PreparedStatement stmt = connection.prepareStatement(query);
            stmt.setString(1, imePlanete);


            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {

                int idMisije = rs.getInt("idMisije");
                String imePlaneteStr = rs.getString("imePlanete");
                int nastanjivaPlaneta = rs.getInt("nastanjivaPlaneta");
                String imeMisije = rs.getString("imeMisije");

                Misija misija = new Misija(idMisije, imePlaneteStr, nastanjivaPlaneta, imeMisije);
                listaMisija.add(misija);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


        return listaMisija;
    }

    public static String getNameOfMission(int idMisije){
        String nameOfMission = "";

        String query = "SELECT imeMisije FROM Misije WHERE idMisije = ?";
        try {
            PreparedStatement stmt = connection.prepareStatement(query);
            stmt.setInt(1, idMisije);
            ResultSet resultSet = stmt.executeQuery();
            if (resultSet.next()) {
                nameOfMission = resultSet.getString("imeMisije");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return nameOfMission;
    }




    public static List<StambeniObjekat> addObjects(String imePlaneteArg){
        List<StambeniObjekat> objectList = new ArrayList<>();
        String query = "SELECT * FROM Stambeniobjekti s JOIN Planete p ON p.imePlanete = s.imePlaneteLokacijeObjekta WHERE p.imePlanete = ? AND s.zakupljen = 0";

        try {
            PreparedStatement stmt = connection.prepareStatement(query);
            stmt.setString(1, imePlaneteArg);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                int idObjekta = rs.getInt("idObjekta");
                String adresaObjekta = rs.getString("adresaObjekta");
                int zakupljen = rs.getInt("zakupljen");
                String imePlaneteLokacijeObjekta = rs.getString("imePlaneteLokacijeObjekta");
                StambeniObjekat stambeniObjekat = new StambeniObjekat(idObjekta, adresaObjekta, zakupljen, imePlaneteLokacijeObjekta);

                objectList.add(stambeniObjekat);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return objectList;
    }

    public static List<Putovanje> addTravel(String imePlanete){
        List<Putovanje> putovanjeList = new ArrayList<>();
        System.out.println(imePlanete);
        String query = "SELECT * FROM Putovanja pt JOIN Planete p ON p.imePlanete = pt.planetaPutovanja WHERE p.imePlanete = ?";

        try {
            PreparedStatement stmt = connection.prepareStatement(query);
            stmt.setString(1, imePlanete);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                int idPutovanja = rs.getInt("idPutovanja");
                Time vremePolaska = rs.getTime("vremePolaska");
                Time vremeStizanja = rs.getTime("vremeStizanja");
                String prevoznoSredstvo = rs.getString("prevoznoSredstvo");
                String planetaPutovanja = rs.getString("planetaPutovanja");
                Putovanje putovanje = new Putovanje(idPutovanja, vremePolaska, vremeStizanja, prevoznoSredstvo, planetaPutovanja);

                putovanjeList.add(putovanje);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return putovanjeList;
    }

    public static void insertBoughtObjects(int idStambeniObjekat, String usernameKorisnika) {
        String insertQuery = "INSERT INTO kupljeniobjekti (kupljeniObjekat, usernameKorisnika) VALUES (?, ?)";
        String updateQuery = "UPDATE Stambeniobjekti SET zakupljen = ? WHERE idObjekta = ?";
        try {
            connection.setAutoCommit(false);

            PreparedStatement insertStatement = connection.prepareStatement(insertQuery);
            insertStatement.setInt(1, idStambeniObjekat);
            insertStatement.setString(2, usernameKorisnika);
            int rowsInserted = insertStatement.executeUpdate();
            System.out.println(rowsInserted + " row(s) inserted into kupljeniobjekti.");

            PreparedStatement updateStatement = connection.prepareStatement(updateQuery);
            updateStatement.setInt(1, 1);
            updateStatement.setInt(2, idStambeniObjekat);
            int rowsUpdated = updateStatement.executeUpdate();
            System.out.println(rowsUpdated + " row(s) updated in Stambeniobjekti.");

            connection.commit();
        } catch (SQLException e) {
            try {
                connection.rollback();
            } catch (SQLException rollbackEx) {
                throw new RuntimeException("Failed to rollback transaction", rollbackEx);
            }
            throw new RuntimeException(e);
        } finally {
            try {
                connection.setAutoCommit(true);
            } catch (SQLException ex) {
                throw new RuntimeException("Failed to set auto-commit back to true", ex);
            }
        }
    }
    
    public static void insertBoughtTickets(int idTicket, int idObject, String usernameKorisnika, String selectedStr, LocalDate date) {

        if(!(selectedStr.isEmpty()) && selectedStr.equals("Buy for all")) {
            int count = 0;
            String query = "SELECT COUNT(idStanovnika) FROM stanovniciplanete st WHERE st.idObjekta = ?";
            try {
                PreparedStatement stmt = connection.prepareStatement(query);
                stmt.setInt(1, idObject);
                ResultSet resultSet = stmt.executeQuery();
                if (resultSet.next()) {
                    count = resultSet.getInt(1);
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }

            String insertQuery = "INSERT INTO kupljenekarte (idPutovanja, usernameKorisnikaTicket, brojKupljenihKarata) VALUES (?, ?, ?)";
            try {
                connection.setAutoCommit(false);
                count += 1;
                PreparedStatement insertStatement = connection.prepareStatement(insertQuery);
                insertStatement.setInt(1, idTicket);
                insertStatement.setString(2, usernameKorisnika);
                insertStatement.setInt(3, count);
                int rowsInserted = insertStatement.executeUpdate();
                System.out.println(rowsInserted + " row(s) inserted into kupljenekarte.");
                System.out.println(count);
                connection.commit();
            } catch (SQLException e) {
                try {
                    connection.rollback();
                } catch (SQLException rollbackEx) {
                    throw new RuntimeException("Failed to rollback transaction", rollbackEx);
                }
                throw new RuntimeException(e);
            }
        }else{
            String insertQuery = "INSERT INTO kupljenekarte (idPutovanja, usernameKorisnikaTicket, brojKupljenihKarata) VALUES (?, ?, ?)";
            try {
                connection.setAutoCommit(false);
                PreparedStatement insertStatement = connection.prepareStatement(insertQuery);
                insertStatement.setInt(1, idTicket);
                insertStatement.setString(2, usernameKorisnika);
                insertStatement.setInt(3, 1);
                int rowsInserted = insertStatement.executeUpdate();
                System.out.println(rowsInserted + " row(s) inserted into kupljenekarte.");
                connection.commit();
            } catch (SQLException e) {
                try {
                    connection.rollback();
                } catch (SQLException rollbackEx) {
                    throw new RuntimeException("Failed to rollback transaction", rollbackEx);
                }
                throw new RuntimeException(e);
            }
        }
    }


    public static List<KupljeniObjekti> addBoughtObjects(String trenutnoRegistrovani) {
        List <KupljeniObjekti> boughtObjects = new ArrayList<>();
        String query = "SELECT * FROM Kupljeniobjekti k WHERE k.usernameKorisnika = ? ";
        try {
            PreparedStatement stmt = connection.prepareStatement(query);
            stmt.setString(1, trenutnoRegistrovani);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {

                int kupljeniObjekatId = rs.getInt("kupljeniObjekat");
                String usernameKorisnika = rs.getString("usernameKorisnika");

                KupljeniObjekti kupljeniObjekat = new KupljeniObjekti(kupljeniObjekatId, usernameKorisnika);
                boughtObjects.add(kupljeniObjekat);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return boughtObjects;
    }
    public static List<KupljeneKarte> addBoughtTickets(String trenutnoRegistrovani) {
        List<KupljeneKarte> boughtTickets = new ArrayList<>();
        String query = "SELECT * FROM Kupljenekarte k WHERE k.usernameKorisnikaTicket = ?";
        try {
            PreparedStatement stmt = connection.prepareStatement(query);
            stmt.setString(1, trenutnoRegistrovani);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {

                int ticketId = rs.getInt("idPutovanja");
                String usernameKorisnika = rs.getString("usernameKorisnikaTicket");
                int kupljeneKarte = rs.getInt("brojKupljenihKarata");

                KupljeneKarte kupljeneKarteIns = new KupljeneKarte(ticketId, usernameKorisnika, kupljeneKarte);
                boughtTickets.add(kupljeneKarteIns);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return boughtTickets;
    }
    public static void insertResident(String name, String surname, String planet, String usernameRegister, int idObject){
        String query = "INSERT INTO stanovniciplanete (imeStanovnika, prezimeStanovnika, imePlaneteNaKojojZivi, userNameRegistrovanog, idObjekta) " +
                "VALUES (?, ?, ?, ?, ?)";
        try {
            PreparedStatement statement = connection.prepareStatement(query);
            connection.setAutoCommit(false);
            statement.setString(1, name);
            statement.setString(2, surname);
            statement.setString(3, planet);
            statement.setString(4, usernameRegister);
            statement.setInt(5, idObject);
            int rowsAffected = statement.executeUpdate();
            System.out.println(rowsAffected + " row(s) inserted.");
            connection.commit();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public static List<String> ticketBuyers(int idObject){
        List<String> buyersList = new ArrayList<>();
        String query = "SELECT * FROM stanovniciplanete st WHERE st.idObjekta = ?";
        try {
            PreparedStatement stmt = connection.prepareStatement(query);
            stmt.setInt(1, idObject);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                String imeStanovnika = rs.getString("imeStanovnika");
                String prezimeStanovnika = rs.getString("prezimeStanovnika");
                String punoIme = imeStanovnika + " " + prezimeStanovnika;
                System.out.println("puno " + punoIme);
                buyersList.add(punoIme);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return buyersList;
    }









}



