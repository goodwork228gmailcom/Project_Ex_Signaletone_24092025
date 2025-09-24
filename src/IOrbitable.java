/**
 * Interface IOrbitable.
 * <p>
 * Définit le contrat pour tout astre qui peut en orbiter un autre.
 * </p>
 */
public interface IOrbitable {
    /**
     * Permet à l'astre courant d'orbiter autour d'un autre.
     *
     * @param a l'astre autour duquel il orbite
     */
    void orbiter(Astre a);
}
