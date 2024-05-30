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


    /**
     *
     * select department_id, avg(salary) from hr.employees
     * join hr.departments using(department_id) where department_id between 59 and 101 group by department_id order by avg(salary) asc
     *
     *
     * */
    public static void addNastanjivFlag(){

//
//        try {
//            // 2. SQL upit za dobijanje temperature planete
//            String sql = "SELECT p.temperatura " +
//                    "FROM planeta p " +
//                    "JOIN misija m ON p.naziv = m.naziv_planete " +
//                    "WHERE m.id_misije = ?";
//
//            PreparedStatement preparedStatement = connection.prepareStatement(sql);
//
//            // 3. Izvršenje upita i dobijanje rezultata
//            ResultSet resultSet = preparedStatement.executeQuery();
//
//            if (resultSet.next()) {
//                int temperatura = resultSet.getInt("najnizeZabelezenaTemp");
//
//                // 4. Provera temperaturnog opsega
//                if (temperatura > 200 && temperatura < 250) {
//                    System.out.println("Temperatura je u željenom opsegu.");
//                } else {
//                    System.out.println("Temperatura nije u željenom opsegu.");
//                }
//            } else {
//                System.out.println("Nije pronađena planeta za dati ID misije.");
//            }
//
//            // 5. Zatvaranje resursa
//            resultSet.close();
//            preparedStatement.close();
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
    }




}



