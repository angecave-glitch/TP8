package champollion;

public class UE {

    // Attributs
    private final String myIntitule;
    public int heuresCM;
    public int heuresTD;
    public int heuresTP;

    // Constructeur fourni par le professeur
    public UE(String intitule) {
        myIntitule = intitule;
    }

    // Deuxième constructeur
    public UE(String intitule, int heuresCM, int heuresTD, int heuresTP) {
        myIntitule = intitule;
        this.heuresCM = heuresCM;
        this.heuresTD = heuresTD;
        this.heuresTP = heuresTP;
    }

    // Getters
    public String getIntitule() {
        return myIntitule;
    }

    public int getHeuresCM() {
        return heuresCM;
    }

    public int getHeuresTD() {
        return heuresTD;
    }

    public int getHeuresTP() {
        return heuresTP;
    }
}