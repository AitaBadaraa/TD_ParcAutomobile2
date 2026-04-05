package sn.aaytaah.l2gl.app.service;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;
import sn.aaytaah.l2gl.app.model.Vehicule;
import sn.aaytaah.l2gl.app.model.Entretien;
import sn.aaytaah.l2gl.app.model.EtatVehicule;
import sn.aaytaah.l2gl.app.model.Location;
import sn.aaytaah.l2gl.app.model.LigneRapport;

public class ParcAutoService {
    private List<Vehicule> vehicules = new ArrayList<>();
    private Map<String, Vehicule> indexParMat = new HashMap<>();
    private Map<Long, List<Entretien>> entretiensParVehiculeId = new HashMap<>();

    public void ajouterVehicule(Vehicule v) {
        if (v == null || v.getImmatriculation() == null) {
            return;
        } else if (indexParMat.containsKey(v.getImmatriculation())) {
            System.out.println("Doublons detecte !!");
            return;
        }

        vehicules.add(v);
        indexParMat.put(v.getImmatriculation(), v);
    }

    public void supprimerVehicule(String immat) {
        Vehicule v = indexParMat.get(immat);
        if (v != null) {
            vehicules.remove(v);
            indexParMat.remove(immat);
        }
    }

    public Vehicule rechercher(String immat) {
        return indexParMat.get(immat);
    }

    public Set<Vehicule> vehiculesUniques(){
        return HashSet<>(vehicules);
    }

    public void ajouterEntretien(Entretien e) {

        if (e == null || e.getVehiculeId() == null) {
            return;
        }

        // récupérer la liste existante ou créer une nouvelle
        List<Entretien> liste = entretiensParVehiculeId.get(e.getVehiculeId());
        if (liste == null) {
            liste = new ArrayList<>();
            entretiensParVehiculeId.put(e.getVehiculeId(), liste);
        }

        liste.add(e);

    }

    public List<Entretien> getEntretiens(Long vehiculeId) {
        List<Entretien> liste = entretiensParVehiculeId.get(vehiculeId);

        if (liste == null) {
            return new ArrayList<>();
        }

        return liste;
    }

    public List<LigneRapport> genererRapport() {
        return vehicules.stream()
                .map(v -> new LigneRapport(
                        v.getImmatriculation(),
                        v.getMarque(),
                        v.getEtat(),
                        v.getKilometrage()))
                .toList();
    }

    private List<Vehicule> vehicules = new ArrayList<>();
    private List<Location> locations = new ArrayList<>();

    public void demarrerLocation(Location loc) {
        Vehicule v = loc.getVehicule();

        if (v.getEtat() != EtatVehicule.DISPONIBLE) {
            throw new IllegalStateException("Véhicule non disponible");
        }

        v.setEtat(EtatVehicule.EN_LOCATION);
        locations.add(loc); // important
    }

    public void terminerLocation(Location loc, LocalDate fin) {
        loc.terminer(fin);

        Vehicule v = loc.getVehicule();
        v.setEtat(EtatVehicule.DISPONIBLE);
    }

    public List<Vehicule> vehiculesAReviser() {

        int seuilKm = 100000;
        int seuilAnnee = 2018;
        int seuilDuree = 30;

        return vehicules.stream()
                .filter(v -> v.getKilometrage() > seuilKm
                        || v.getAnnee() < seuilAnnee
                        || locations.stream()
                                .anyMatch(l -> l.getVehicule().equals(v)
                                        && l.dureeJours() > seuilDuree))
                .toList();
    }

    public List<Vehicule> getVehicules() {
        return vehicules;
    }

    public List<Location> getLocations() {
        return locations;
    }
}
