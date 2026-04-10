
package yomna.l2gl.app.app;

import java.time.LocalDate;
import yomna.l2gl.app.model.*;
import yomna.l2gl.app.service.ParcAutoService;
import yomna.l2gl.app.repo.*;

public class Main {
    public static void main(String[] args) {
        ParcAutoService service = new ParcAutoService();
        InMemoryCrud<Vehicule> repo = new InMemoryCrud<>();

        Vehicule v1 = new Vehicule(1L, "AA-111", "Toyota", 160000, EtatVehicule.DISPONIBLE, 2010);
        Vehicule v2 = new Vehicule(2L, "BB-222", "Renault", 80000, EtatVehicule.EN_PANNE, 2015);

        Conducteur c1 = new Conducteur(3L, "Ali", "B123");
        Location loc = new Location(4L, v1, c1, LocalDate.now().minusDays(10), 50);

        service.ajouterVehicule(v1);
        service.ajouterVehicule(v2);

        repo.create(v1);
        repo.readOpt(1L).ifPresent(v -> System.out.println("Trouvé: " + v.afficher()));
        Vehicule v3 = repo.readOpt(99L).orElse(new Vehicule(99L, "TMP-000", "Test", 0, EtatVehicule.DISPONIBLE, 2020));
        System.out.println("Fallback: " + v3.afficher());

        service.demarrerLocation(loc);
        System.out.println("Durée location: " + loc.dureeJours() + " jours");
        service.terminerLocation(loc, LocalDate.now());

        System.out.println("Km moyen: " + service.kilometrageMoyen());
        System.out.println("Nb par état: " + service.nbVehiculesParEtat());

        System.out.println("Rapport véhicules:");
        service.genererRapport().forEach(System.out::println);

        System.out.println("À réviser: " + service.aReviser());
    }
}
