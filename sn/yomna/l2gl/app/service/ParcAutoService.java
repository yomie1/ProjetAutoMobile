package yomna.l2gl.app.service;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;
import yomna.l2gl.app.model.*;

public class ParcAutoService {
    private List<Vehicule> vehicules = new ArrayList<>();
    private Map<String, Vehicule> indexParImmat = new HashMap<>();
    private Map<Long, List<Entretien>> entretiensParVehiculeId = new HashMap<>();

    // Méthodes utilitaires (interfaces fonctionnelles)
    public List<Vehicule> filtrerVehicules(List<Vehicule> src, Testeur<Vehicule> regle) {
        List<Vehicule> resultat = new ArrayList<>();
        for (Vehicule v : src) if (regle.tester(v)) resultat.add(v);
        return resultat;
    }

    public <R> List<R> mapperVehicules(List<Vehicule> src, Transformateur<Vehicule,R> f) {
        List<R> resultat = new ArrayList<>();
        for (Vehicule v : src) resultat.add(f.transformer(v));
        return resultat;
    }

    public void appliquerSurVehicules(List<Vehicule> src, Actionneur<Vehicule> action) {
        for (Vehicule v : src) action.agir(v);
    }

    public void trierVehicules(List<Vehicule> src, Comparateur<Vehicule> cmp) {
        Collections.sort(src, (v1,v2) -> cmp.comparer(v1,v2));
    }

    // Stockage
    public void ajouterVehicule(Vehicule v) {
        vehicules.add(v);
        indexParImmat.put(v.getImmatriculation(), v);
    }

    public void supprimerVehicule(String immat) {
        Vehicule v = indexParImmat.remove(immat);
        if (v != null) vehicules.remove(v);
    }

    public Vehicule rechercher(String immat) {
        return indexParImmat.get(immat);
    }

    public Set<Vehicule> vehiculesUniques() {
        return new HashSet<>(vehicules);
    }

    // Entretien
    public void ajouterEntretien(Entretien e) {
        entretiensParVehiculeId
            .computeIfAbsent(e.getVehicule().getId(), k -> new ArrayList<>())
            .add(e);
    }

    public List<Entretien> getEntretiens(Long vehiculeId) {
        return entretiensParVehiculeId.getOrDefault(vehiculeId, Collections.emptyList());
    }

    // Streams
    public List<Vehicule> vehiculesDisponibles() {
        return vehicules.stream()
            .filter(v -> v.getEtat() == EtatVehicule.DISPONIBLE)
            .toList();
    }

    public List<String> immatriculationsTriees() {
        return vehicules.stream()
            .map(Vehicule::getImmatriculation)
            .sorted()
            .toList();
    }

    public List<Vehicule> top3Kilometrage() {
        return vehicules.stream()
            .sorted((a,b) -> Integer.compare(b.getKilometrage(), a.getKilometrage()))
            .limit(3)
            .toList();
    }

    public double kilometrageMoyen() {
        return vehicules.stream()
            .mapToInt(Vehicule::getKilometrage)
            .average()
            .orElse(0);
    }

    public Map<EtatVehicule, Long> nbVehiculesParEtat() {
        return vehicules.stream()
            .collect(Collectors.groupingBy(Vehicule::getEtat, Collectors.counting()));
    }

    public Map<Vehicule, Integer> coutsEntretiensParVehicule() {
        return entretiensParVehiculeId.values().stream()
            .flatMap(List::stream)
            .collect(Collectors.groupingBy(
                Entretien::getVehicule,
                Collectors.summingInt(Entretien::getCout)
            ));
    }

    public List<LigneRapport> genererRapport() {
        return vehicules.stream()
            .map(v -> new LigneRapport(v.getImmatriculation(), v.getMarque(), v.getEtat(), v.getKilometrage()))
            .toList();
    }

    // Locations
    public void demarrerLocation(Location loc) {
        loc.getVehicule().setEtat(EtatVehicule.EN_LOCATION);
    }

    public void terminerLocation(Location loc, LocalDate fin) {
        loc.terminer(fin);
        loc.getVehicule().setEtat(EtatVehicule.DISPONIBLE);
    }

    public List<Vehicule> aReviser() {
        return vehicules.stream()
            .filter(v -> v.getKilometrage() > 150000 
                      || (LocalDate.now().getYear() - v.getAnnee()) > 15
                      || v.getEtat() == EtatVehicule.EN_LOCATION)
            .toList();
    }
}
