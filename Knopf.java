import greenfoot.*;
import java.util.List;

public class Knopf extends Actor
{
    private boolean istGruen; // Speichert, ob es der Like- oder Dislike-Button ist

    // Konstruktor: true = Grün, false = Rot
    public Knopf(boolean istGruen) {
        this.istGruen = istGruen;
        
        // Zeichnet einen einfachen runden Button
        GreenfootImage img = new GreenfootImage(60, 60);
        if (istGruen) {
            img.setColor(Color.GREEN);
        } else {
            img.setColor(Color.RED);
        }
        img.fillOval(0, 0, 60, 60);
        setImage(img);
    }

    public void act() {
        // Wenn dieser Button angeklickt wird...
        if (Greenfoot.mouseClicked(this)) {
            
            // ...holen wir uns die UI-Karte aus der Welt...
            List<UI> karten = getWorld().getObjects(UI.class);
            
            if (!karten.isEmpty()) {
                UI aktuelleKarte = karten.get(0); // Die erste gefundene UI-Karte
                
                // HIER KÖNNTEST DU SPÄTER DEN ALGORITHMUS FÜTTERN:
                if (istGruen) {
                    System.out.println("Gefällt mir geklickt!"); 
                    // z.B. merke in DB: Nutzer mag Profil X
                } else {
                    System.out.println("Dislike geklickt!");
                    // z.B. merke in DB: Nutzer mag Profil X nicht
                }
                
                // Neues Profil laden
                aktuelleKarte.naechstesProfil();
            }
        }
    }
}