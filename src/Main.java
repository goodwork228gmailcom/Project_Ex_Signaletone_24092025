/**
 * Classe Main.
 * <p>
 * Point d'entrée du programme : crée le Soleil, des planètes et satellites.
 * </p>
 */
public class Main {
    public static void main(String[] args) {
        Soleil soleil = Soleil.getInstance();

        Planete terre = new Terre();
        Planete mars = new Mars();

        // Orbite autour du Soleil
        terre.orbiter(soleil);
        mars.orbiter(soleil);

        // Satellites
        Satellite lune = new Satellite("Lune");
        lune.orbiter(terre);

        Satellite phobos = new Satellite("Phobos");
        Satellite deimos = new Satellite("Deimos");
        phobos.orbiter(mars);
        deimos.orbiter(mars);

        // Affichage
        soleil.afficherPlanetes();
        terre.afficherSatellites();
        mars.afficherSatellites();
    }
}
