package sn.aaytaah.l2gl.app.model;

import java.time.LocalDate;
import java.util.Optional;

public class Location extends Entite {

    private final Vehicule vehicule;
    private final Conducteur conducteur;
    private final LocalDate dateDebut;
    private Optional<LocalDate> dateFin;
    private final int prixJour;

    public Location(Long id, Vehicule vehicule, Conducteur conducteur,
            LocalDate dateDebut, Optional<LocalDate> dateFin, int prixJour) {

        super(id);

        if (vehicule == null)
            throw new IllegalArgumentException("Vehicule requis");
        if (conducteur == null)
            throw new IllegalArgumentException("Conducteur requis");
        if (dateDebut == null)
            throw new IllegalArgumentException("Date début invalide");
        if (prixJour < 0)
            throw new IllegalArgumentException("Prix invalide");

        this.vehicule = vehicule;
        this.conducteur = conducteur;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin == null ? Optional.empty() : dateFin;
        this.prixJour = prixJour;
    }

    public Vehicule getVehicule() {
        return vehicule;
    }

    public Conducteur getConducteur() {
        return conducteur;
    }

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public Optional<LocalDate> getDateFin() {
        return dateFin;
    }

    public int getPrixJour() {
        return prixJour;
    }

    public void terminer(LocalDate fin) {
        if (fin == null || fin.isBefore(dateDebut)) {
            throw new IllegalArgumentException("Date de fin invalide");
        }
        this.dateFin = Optional.of(fin);
    }

    public long dureeJours() {
        LocalDate fin = dateFin.orElse(LocalDate.now());
        return java.time.temporal.ChronoUnit.DAYS.between(dateDebut, fin);
    }

    @Override
    public String afficher() {
        return "Location [" + getId() + "] - " +
                vehicule.getImmatriculation() +
                " - Conducteur: " + conducteur.getNom() +
                " - Début: " + dateDebut +
                " - Fin: " + dateFin.orElse(null) +
                " - Prix/jour: " + prixJour;
    }

    @Override
    public long dureeJours() {
        LocalDate fin = dateFin.orElse(LocalDate.now());
        return java.time.temporal.ChronoUnit.DAYS.between(dateDebut, fin);
    }

    public void terminer(LocalDate fin) {
        if (fin == null) {
            throw new IllegalArgumentException("Date de fin null interdite");
        }
        if (fin.isBefore(dateDebut)) {
            throw new IllegalArgumentException("Date fin < date début");
        }
        if (dateFin.isPresent()) {
            throw new IllegalStateException("Location déjà terminée");
        }

        this.dateFin = Optional.of(fin);
    }

}