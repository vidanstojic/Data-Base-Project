package project.model.utility;

import lombok.Getter;
import project.model.Planeta;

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


    /**
     *
     * select department_id, avg(salary) from hr.employees
     * join hr.departments using(department_id) where department_id between 59 and 101 group by department_id order by avg(salary) asc
     *
     *
     * */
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
    public static void dodajNastanjivog() {
        String query = "SELECT imePlanete FROM Misije WHERE nastanjivaPlaneta = 1";
        try {
            PreparedStatement stmt = connection.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                String planeta = rs.getString("imePlanete");

                System.out.println(planeta);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}



