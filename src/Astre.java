/**
 * Classe abstraite Astre.
 * <p>
 * Représente un astre générique du système solaire (planète, satellite...).
 * </p>
 */
public abstract class Astre {
    protected String nom;

    public Astre(String nom) {
        this.nom = nom;
    }

    /**
     * Retourne le nom de l'astre.
     *
     * @return nom
     */
    public String getNom() {
        return nom;
    }
}
