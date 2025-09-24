import java.util.ArrayList;
import java.util.List;

/**
 * Classe Soleil (Singleton).
 * <p>
 * Représente l'unique Soleil du système solaire.
 * </p>
 */
public class Soleil extends Astre {
    private static Soleil instance;
    private List<Planete> planetes;

    private Soleil() {
        super("Soleil");
        planetes = new ArrayList<>();
    }

    public static Soleil getInstance() {
        if (instance == null) {
            instance = new Soleil();
        }
        return instance;
    }

    public void ajouterPlanete(Planete p) {
        planetes.add(p);
    }

    public void afficherPlanetes() {
        System.out.println("Planètes autour du Soleil :");
        for (Planete p : planetes) {
            System.out.println("- " + p.getNom());
        }
    }
}
