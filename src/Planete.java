import java.util.ArrayList;
import java.util.List;

/**
 * Classe Planete.
 * <p>
 * Représente une planète orbitant autour du Soleil et ayant des satellites.
 * </p>
 */
public class Planete extends Astre implements IOrbitable {
    private Soleil soleil;
    private List<Satellite> satellites;

    public Planete(String nom) {
        super(nom);
        this.satellites = new ArrayList<>();
    }

    @Override
    public void orbiter(Astre a) {
        if (a instanceof Soleil) {
            this.soleil = (Soleil) a;
            ((Soleil) a).ajouterPlanete(this);
        }
    }

    public void ajouterSatellite(Satellite s) {
        satellites.add(s);
    }

    public void afficherSatellites() {
        System.out.println("Satellites de " + nom + " :");
        for (Satellite s : satellites) {
            System.out.println("- " + s.getNom());
        }
    }
}
