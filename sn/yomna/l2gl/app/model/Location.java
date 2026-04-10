package yomna.l2gl.app.model;

import java.time.LocalDate;
import java.util.Optional;
import java.time.temporal.ChronoUnit;

public class Location extends Entite {
    private final Vehicule vehicule;
    private final Conducteur conducteur;
    private final LocalDate dateDebut;
    private Optional<LocalDate> dateFin;
    private final int prixJour;

    public Location(Long id, Vehicule vehicule, Conducteur conducteur, LocalDate dateDebut, int prixJour) {
        super(id);
        if (prixJour < 0) throw new IllegalArgumentException("Prix négatif");
        this.vehicule = vehicule;
        this.conducteur = conducteur;
        this.dateDebut = dateDebut;
        this.dateFin = Optional.empty();
        this.prixJour = prixJour;
    }

    public Vehicule getVehicule() { return vehicule; }
    public Conducteur getConducteur() { return conducteur; }
    public LocalDate getDateDebut() { return dateDebut; }
    public Optional<LocalDate> getDateFin() { return dateFin; }
    public int getPrixJour() { return prixJour; }

    public void terminer(LocalDate fin) {
        if (fin.isBefore(dateDebut)) throw new IllegalArgumentException("Date fin < début");
        this.dateFin = Optional.of(fin);
        vehicule.setEtat(EtatVehicule.DISPONIBLE);
    }

    public long dureeJours() {
        LocalDate fin = dateFin.orElse(LocalDate.now());
        return ChronoUnit.DAYS.between(dateDebut, fin);
    }

    @Override
    public String afficher() {
        return "Location de " + vehicule.getImmatriculation() + " par " + conducteur.getNom() +
               " du " + dateDebut + " au " + dateFin.orElse(LocalDate.now());
    }
}
