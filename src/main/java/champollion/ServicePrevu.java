package champollion;

public class ServicePrevu {

    // Attributs
    public int volumeCM;
    public int volumeTD;
    public int volumeTP;

    // Constructeur
    public ServicePrevu(int volumeCM, int volumeTD, int volumeTP) {
        this.volumeCM = volumeCM;
        this.volumeTD = volumeTD;
        this.volumeTP = volumeTP;
    }

    // Getters
    public int getVolumeCM() {
        return volumeCM;
    }

    public int getVolumeTD() {
        return volumeTD;
    }

    public int getVolumeTP() {
        return volumeTP;
    }
}