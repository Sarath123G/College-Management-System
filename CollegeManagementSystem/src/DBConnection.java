/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.sql.Connection;
import java.sql.DriverManager;
/**
 *
 * @author Greeshma
 */
public class DBConnection {
     public static Connection getConnection() {

        try {

            Class.forName("oracle.jdbc.driver.OracleDriver");

            Connection con = DriverManager.getConnection(
                "jdbc:oracle:thin:@//localhost:1521/FREEPDB1",
                "system",
                "1234"
            );

            return con;

        } catch (Exception e) {
            System.out.println(e);
            return null;
        }
    }
}
