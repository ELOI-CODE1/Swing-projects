package src;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Database {
    static final String db_url="jdbc:sqlite:myLoginApp.db";

    public static void initialize(){
        try(Connection conn = DriverManager.getConnection(db_url)) {
            String sql = "CREATE TABLE IF NOT EXISTS users (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT,"+
                        "username TEXT NOT NULL,"+
                        "password TEXT NOT NULL)";
            conn.createStatement().execute(sql);
            System.out.println("Database ready");
        } catch (SQLException e) {
            // TODO: handle exception
            System.out.println("DB Error: "+e.getMessage());
        }
    }

    public static boolean saveUser(String username, String password){
        try(Connection conn=DriverManager.getConnection(db_url)) {
            String sql ="INSERT INTO users (username,password) VALUES (?,?)";
            PreparedStatement stmt=conn.prepareStatement(sql);
            stmt.setString(1, username);
            stmt.setString(2, password);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            // TODO: handle exception
            System.out.println("Error saving user: "+e.getMessage());
            return false;
        }
    }
}
