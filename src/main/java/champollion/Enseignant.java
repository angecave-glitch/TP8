package champollion;

import java.util.HashMap;
import java.util.ArrayList;

public class Enseignant extends Personne {

    // Attributs
    private HashMap<UE, ServicePrevu> enseignements;
    private ArrayList<Intervention> interventionsPlanifiees;

    // Constructeur
    public Enseignant(String nom, String email) {
        super(nom, email);
        enseignements = new HashMap<>();
        interventionsPlanifiees = new ArrayList<>();
    }

    public void ajouteEnseignement(UE ue, int volumeCM, int volumeTD, int volumeTP) {

    if (enseignements.containsKey(ue)) {

        ServicePrevu service = enseignements.get(ue);

        service.volumeCM += volumeCM;
        service.volumeTD += volumeTD;
        service.volumeTP += volumeTP;

    } else {

        ServicePrevu service = new ServicePrevu(volumeCM, volumeTD, volumeTP);
        enseignements.put(ue, service);
    }
}

    // Calculer le nombre total d'heures équivalent TD
    public int heuresPrevues() {
        double total = 0;

        for (ServicePrevu service : enseignements.values()) {
            total = total + service.getVolumeCM() * 1.5
                          + service.getVolumeTD()
                          + service.getVolumeTP() * 0.75;
        }

        return (int) Math.round(total);
    }

    // Calculer le nombre d'heures prévues pour une UE
    public int heuresPrevuesPourUE(UE ue) {
        ServicePrevu service = enseignements.get(ue);

        if (service == null) {
            return 0;
        }

        double total = service.getVolumeCM() * 1.5
                     + service.getVolumeTD()
                     + service.getVolumeTP() * 0.75;

        return (int) Math.round(total);
    }

    // Vérifier si l'enseignant est en sous-service
    public boolean enSousService() {
        return heuresPrevues() < 192;
    }

    // Calculer le nombre d'heures restantes à planifier
    public int resteAPlanifier(UE ue, TypeIntervention type) {
        ServicePrevu service = enseignements.get(ue);

        if (service == null) {
            return 0;
        }

        int heuresPrevues = 0;

        switch (type) {
            case CM:
                heuresPrevues = service.getVolumeCM();
                break;

            case TD:
                heuresPrevues = service.getVolumeTD();
                break;

            case TP:
                heuresPrevues = service.getVolumeTP();
                break;
        }

        int heuresPlanifiees = 0;

        for (Intervention inter : interventionsPlanifiees) {
            if (inter.getMatiere().equals(ue)
                    && inter.getType() == type
                    && !inter.isAnnulee()) {

                heuresPlanifiees = heuresPlanifiees + inter.getDuree();
            }
        }

        return heuresPrevues - heuresPlanifiees;
    }

    // Ajouter une intervention à l'emploi du temps
    public void ajouteIntervention(Intervention inter) {

        if (inter.getIntervenant() != this) {
            throw new IllegalArgumentException(
                "Cette intervention concerne un autre enseignant"
            );
        }

        int reste = resteAPlanifier(
            inter.getMatiere(),
            inter.getType()
        );

        if (inter.getDuree() > reste) {
            throw new IllegalArgumentException(
                "Le volume horaire prévu est dépassé"
            );
        }

        interventionsPlanifiees.add(inter);
    }
}