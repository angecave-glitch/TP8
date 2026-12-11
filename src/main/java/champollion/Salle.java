package champollion;

public class Salle {

    // Attributs
    public String intitule;
    public int capacite;

    // Constructeur
    public Salle(String intitule, int capacite) {
        this.intitule = intitule;
        this.capacite = capacite;
    }

    // Getters
    public String getIntitule() {
        return intitule;
    }

    public int getCapacite() {
        return capacite;
    }
}