import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        try{
            Database db = Database.getInstance();
        } catch (SQLException e) {
            System.err.println("Errore nella connessione al database");
            System.exit(-1);
        }
    }

}
