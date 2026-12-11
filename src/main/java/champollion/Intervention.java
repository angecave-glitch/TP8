package champollion;

import java.time.LocalDate;

public class Intervention {

    // Attributs
    public LocalDate debut;
    public int duree;
    public boolean annulee = false;
    public int heureDebut;

    // Associations
    public final Salle lieu;
    public final UE matiere;
    public final Enseignant intervenant;
    public TypeIntervention type;

    // Constructeur
    public Intervention(LocalDate debut, int duree, int heureDebut,
                        Salle lieu, UE matiere, Enseignant intervenant,
                        TypeIntervention type) {

        this.debut = debut;
        this.duree = duree;
        this.heureDebut = heureDebut;
        this.lieu = lieu;
        this.matiere = matiere;
        this.intervenant = intervenant;
        this.type = type;
    }

    // Getters
    public LocalDate getDebut() {
        return debut;
    }

    public int getDuree() {
        return duree;
    }

    public boolean isAnnulee() {
        return annulee;
    }

    public int getHeureDebut() {
        return heureDebut;
    }

    public Salle getLieu() {
        return lieu;
    }

    public UE getMatiere() {
        return matiere;
    }

    public Enseignant getIntervenant() {
        return intervenant;
    }

    public TypeIntervention getType() {
        return type;
    }
}