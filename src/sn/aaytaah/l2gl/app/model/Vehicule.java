package sn.aaytaah.l2gl.app.model;

public class Vehicule extends Entite {

    private final String immatriculation;
    private final String marque;
    private int kilometrage;
    private EtatVehicule etat;
    private final int annee;

    public Vehicule(Long id, String immatriculation, String marque,
            int kilometrage, EtatVehicule etat, int annee) {

        super(id);

        if (immatriculation == null || immatriculation.isBlank()) {
            throw new IllegalArgumentException("Immatriculation invalide");
        }
        if (marque == null || marque.isBlank()) {
            throw new IllegalArgumentException("Marque invalide");
        }
        if (kilometrage < 0) {
            throw new IllegalArgumentException("Kilométrage invalide");
        }
        if (annee < 1990) {
            throw new IllegalArgumentException("Année invalide (>= 1990)");
        }

        this.immatriculation = immatriculation;
        this.marque = marque;
        this.kilometrage = kilometrage;
        this.etat = etat;
        this.annee = annee;
    }

    public String getImmatriculation() {
        return immatriculation;
    }

    public String getMarque() {
        return marque;
    }

    public int getKilometrage() {
        return kilometrage;
    }

    public EtatVehicule getEtat() {
        return etat;
    }

    public int getAnnee() {
        return annee;
    }

    public void setKilometrage(int km) {
        if (km < 0)
            throw new IllegalArgumentException("Kilométrage négatif interdit");
        this.kilometrage = km;
    }

    public void setEtat(EtatVehicule e) {
        if (e == null)
            throw new IllegalArgumentException("Etat invalide");
        this.etat = e;
    }

    @Override
    public String afficher() {
        return "Vehicule [" + getId() + "] - " +
                immatriculation + " - " + marque +
                " - " + kilometrage + " km - " +
                etat + " - " + annee;
    }

}