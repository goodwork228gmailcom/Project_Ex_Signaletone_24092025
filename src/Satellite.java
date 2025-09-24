/**
 * Classe Satellite.
 * <p>
 * Représente un satellite orbitant autour d'une planète.
 * </p>
 */
public class Satellite extends Astre implements IOrbitable {
    private Planete planete;

    public Satellite(String nom) {
        super(nom);
    }

    @Override
    public void orbiter(Astre a) {
        if (a instanceof Planete) {
            this.planete = (Planete) a;
            ((Planete) a).ajouterSatellite(this);
        }
    }
}
