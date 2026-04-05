package sn.aaytaah.l2gl.app;

import sn.aaytaah.l2gl.app.model.Conducteur;
import sn.aaytaah.l2gl.app.model.Entretien;
import sn.aaytaah.l2gl.app.model.Location;
import sn.aaytaah.l2gl.app.service.ParcAutoService;
import sn.aaytaah.l2gl.app.model.Entite;
import sn.aaytaah.l2gl.app.model.EtatVehicule;
import sn.aaytaah.l2gl.app.model.LigneRapport;
import sn.aaytaah.l2gl.app.model.Vehicule;
import sn.aaytaah.l2gl.app.repo.Crud;
import sn.aaytaah.l2gl.app.repo.InMemoryCrud;

import java.time.LocalDate;
import java.util.*;

public class Main {

    public static void main(String[] args) {

        Vehicule v = new Vehicule(1L, "DK-123-AA", "Toyota", 100000, EtatVehicule.DISPONIBLE, 2020);
        Conducteur c = new Conducteur(2L, "Aita", "B123");
        Entretien e = new Entretien(3L, v, LocalDate.now(), "Vidange", 20000);
        Location l = new Location(4L, v, c, LocalDate.now(), Optional.empty(), 15000);

        List<Entite> liste = new ArrayList<>();
        liste.add(v);
        liste.add(c);
        liste.add(e);
        liste.add(l);

        System.out.println("Affichage polymorphe");

        for (Entite ent : liste) {
            System.out.println(ent.afficher());
        }
        ;

        // Crud<Vehicule> vehiculeRepo = new InMemoryCrud<>();

        // Vehicule v1 = new Vehicule(1L, "DK-456-AA", "Toyota", 100000,
        // EtatVehicule.DISPONIBLE, 2020);
        // Vehicule v2 = new Vehicule(2L, "DK-456-BB", "Peugeot", 80000,
        // EtatVehicule.EN_LOCATION, 2019);

        // // CREATE
        // vehiculeRepo.create(v1);
        // vehiculeRepo.create(v2);

        // // TEST doublon
        // try {
        // vehiculeRepo.create(v1);
        // } catch (Exception e) {
        // System.out.println(e.getMessage());
        // }

        // // READ
        // System.out.println("\nREAD:");
        // System.out.println(vehiculeRepo.read(1L).afficher());

        // // READ inexistant
        // try {
        // vehiculeRepo.read(99L);
        // } catch (Exception e) {
        // System.out.println(e.getMessage());
        // }

        // // UPDATE
        // Vehicule v1Modif = new Vehicule(1L, "DK-123-AA", "Toyota", 120000,
        // EtatVehicule.EN_REVISION, 2020);
        // vehiculeRepo.update(v1Modif);

        // System.out.println("\nAprès update:");
        // System.out.println(vehiculeRepo.read(1L).afficher());

        // // UPDATE inexistant
        // try {
        // vehiculeRepo.update(new Vehicule(99L, "X", "X", 0, EtatVehicule.DISPONIBLE,
        // 2020));
        // } catch (Exception e) {
        // System.out.println(e.getMessage());
        // }

        // // DELETE
        // vehiculeRepo.delete(2L);

        // // DELETE inexistant
        // try {
        // vehiculeRepo.delete(99L);
        // } catch (Exception e) {
        // System.out.println(e.getMessage());
        // }

        // // FIND ALL
        // System.out.println("\nTous les véhicules:");
        // for (Vehicule v : vehiculeRepo.findAll()) {
        // System.out.println(v.afficher());
        // }

        // readOpt() -> jamais null
        // orElse -> valeur par défaut
        // orElseThrow -> erreur contrôlée
        // ifPresent -> action conditionnelle
        // Crud<Vehicule> repo = new InMemoryCrud<>();

        // Vehicule v1 = new Vehicule(1L, "DK-123-AA", "Toyota", 100000, EtatVehicule.DISPONIBLE, 2020);
        // repo.create(v1);

        // // orElse
        // Vehicule v = repo.readOpt(99L)
        //         .orElse(new Vehicule(0L, "DEFAULT", "X", 0, EtatVehicule.EN_PANNE, 2000));
        // System.out.println(v.afficher());

        // // orElseThrow
        // Vehicule v2 = repo.readOpt(1L)
        //         .orElseThrow(() -> new RuntimeException("Non trouvé"));
        // System.out.println(v2.afficher());

        // // ifPresent
        // repo.readOpt(1L)
        //         .ifPresent(x -> System.out.println("Présent : " + x.afficher()));

        // ParcAutoService parc = new ParcAutoService();

        // parc.ajouterVehicule(new Vehicule(1L, "DK-123-AA", "Toyota", 100000, EtatVehicule.DISPONIBLE, 2020));
        // parc.ajouterVehicule(new Vehicule(2L, "DK-456-BB", "Peugeot", 80000, EtatVehicule.EN_PANNE, 2019));
        // parc.ajouterVehicule(new Vehicule(3L, "DK-789-CC", "Hyundai", 150000, EtatVehicule.EN_LOCATION, 2018));

        // System.out.println("=== Rapport ===");

        // List<LigneRapport> rapport = parc.genererRapport();

        // for (LigneRapport ligne : rapport) {
        //     System.out.println(ligne.immat() + " | " + ligne.marque() + " | " + ligne.etat() + " | " + ligne.km() + " km");
        // }

        // ParcAutoService parc = new ParcAutoService();

        // // Création véhicules
        // Vehicule v1 = new Vehicule(1L, "DK-123-AA", "Toyota", 120000, EtatVehicule.DISPONIBLE, 2015);
        // Vehicule v2 = new Vehicule(2L, "DK-456-BB", "Peugeot", 80000, EtatVehicule.DISPONIBLE, 2020);

        // parc.getVehicules().add(v1);
        // parc.getVehicules().add(v2);

        // // Conducteur
        // Conducteur c = new Conducteur(3L, "Aita", "B123");

        // // Location
        // Location loc = new Location(4L, v1, c,LocalDate.now().minusDays(40), Optional.empty(),15000);

        // // démarrer
        // parc.demarrerLocation(loc);

        // // terminer
        // parc.terminerLocation(loc, LocalDate.now());

        // // Stats
        // System.out.println("Kilométrage moyen : " + parc.getKilometrageMoyen());

        // // Rapport
        // System.out.println("\n=== Rapport ===");
        // parc.genererRapport().forEach(r -> System.out.println(r.immat() + " | " + r.marque() + " | " + r.etat() + " | " + r.km()));

        // // À réviser
        // System.out.println("\n=== Véhicules à réviser ===");
        // parc.vehiculesAReviser().forEach(v -> System.out.println(v.afficher()));
    }
}