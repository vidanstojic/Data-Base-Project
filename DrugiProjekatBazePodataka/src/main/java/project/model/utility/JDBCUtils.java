package project.model.utility;

import lombok.Getter;

import java.sql.*;
import java.time.LocalDate;
import java.util.Properties;

@Getter

public class JDBCUtils {
    public static Connection connection = null;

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




}



