import greenfoot.*;

public class UI extends Actor
{
    private String name;
    private String alter;
    private String pol;
    private String beschreibung;

    // Eine simple Liste mit Dummy-Daten zum Testen.
    // Später kannst du hier stattdessen deine Datenbank abfragen!

    public UI() {
        // Direkt beim Erstellen der Karte ein zufälliges Profil laden
    }
    protected void addedToWorld(World world) {
        // Jetzt ist die Karte in der Welt und wir können das erste Profil laden
        naechstesProfil();
        getWorld().addObject(new Knopf(false), 200, 440);
        getWorld().addObject(new Knopf(true), 400, 440);
    }

    public void naechstesProfil() {
        String[] profil = getWorld().getObjects(Abfrage.class).get(0).getNewProfile();

        this.name = profil[0];
        this.alter = profil[1];
        this.pol = profil[2];
        this.beschreibung = profil[3];

        zeichneKarte();
    }

    private void zeichneKarte() {
        // Karte erstellen
        GreenfootImage image = new GreenfootImage(275, 450);

        // Hintergrund weiß füllen
        image.setColor(Color.WHITE);
        image.fillRect(0, 0, 275, 450);

        // Textfarbe und Schriftart setzen
        image.setColor(Color.BLACK);
        image.setFont(new Font("Arial", true, false, 24));

        // Text direkt AUF das Bild zeichnen (x, y Koordinaten)
        image.drawString(name + ", " + alter, 20, 300);

        // Etwas kleinere Schrift für die politische Richtung
        image.setFont(new Font("Arial", false, false, 18));
        image.drawString(pol, 20, 330);

        // Schriftart für Beschreibung (Größe 14)
        image.setFont(new Font("Arial", false, false, 14));
        image.drawString(beschreibung, 20, 370); // Y-Koordinate 370 ist unter 'pol'

        // Das fertige Bild als Aussehen des Actors setzen
        setImage(image);   
    }

    public void act() {
        // Die act-Methode bleibt leer, da die Karte nur reagieren 
        // muss, wenn ein Button gedrückt wird!
    }
}