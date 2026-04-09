import greenfoot.*;  
import java.sql.*;

public class Abfrage extends Actor
{
    private boolean schonGelaufen = false;   

    public void act() 
    {
        if (schonGelaufen) return;            
        schonGelaufen = true;                 

        System.out.println("Abfrage gestartet, UI wird erstellt...");
        
        UI ui = new UI();
        this.getWorld().addObject(ui, 300, 250);
    }  

    public static String[] getNewProfile() {

        String[] s = {"Unbekannt", "?", "Keine", "Keine Beschreibung verfügbar."};
        
        Connection cn = null;
        Statement  st = null;
        ResultSet  rs = null;
        
        try {
            Class.forName( "com.mysql.cj.jdbc.Driver" );
            cn = DriverManager.getConnection( "jdbc:mysql://sql7.freesqldatabase.com/sql7817972", "sql7817972", "Q3ylYu8mY8" );
            st = cn.createStatement();
            
            rs = st.executeQuery( "SELECT * FROM Veit_Profil ORDER BY RAND() LIMIT 1" );

            if (rs.next()) {
                s[0] = rs.getString(2);
                s[1] = rs.getString(3);
                s[2] = rs.getString(5);
                s[3] = rs.getString(4);
            } else {
                System.out.println("Die Datenbank-Tabelle ist leer!");
            }

        } catch( Exception ex ) {
            System.out.println("Datenbank-Fehler: " + ex.getMessage());
        } finally {
            // Verbindungen immer sauber schließen
            try { if( rs != null ) rs.close(); } catch( Exception ex ) {}
            try { if( st != null ) st.close(); } catch( Exception ex ) {}
            try { if( cn != null ) cn.close(); } catch( Exception ex ) {}
        }

        return s;
    }
}
