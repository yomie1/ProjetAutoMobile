package yomna.l2gl.app.model;

public class Vehicule extends Entite {
    private final String immatriculation;
    private final String marque;
    private int kilometrage;
    private EtatVehicule etat;
    private final int annee;

    public Vehicule(Long id, String immatriculation, String marque, int kilometrage, EtatVehicule etat, int annee) {
        super(id);
        if (immatriculation == null || immatriculation.isBlank()) throw new IllegalArgumentException("Immatriculation vide");
        if (marque == null || marque.isBlank()) throw new IllegalArgumentException("Marque vide");
        if (kilometrage < 0) throw new IllegalArgumentException("Kilométrage négatif");
        if (annee < 1990) throw new IllegalArgumentException("Année invalide");
        this.immatriculation = immatriculation;
        this.marque = marque;
        this.kilometrage = kilometrage;
        this.etat = etat;
        this.annee = annee;
    }

    public String getImmatriculation() { return immatriculation; }
    public String getMarque() { return marque; }
    public int getKilometrage() { return kilometrage; }
    public EtatVehicule getEtat() { return etat; }
    public int getAnnee() { return annee; }

    public void setKilometrage(int km) { if (km < 0) throw new IllegalArgumentException("Km négatif"); this.kilometrage = km; }
    public void setEtat(EtatVehicule e) { this.etat = e; }

    @Override
    public String afficher() {
        return immatriculation + " - " + marque + " (" + kilometrage + " km, " + etat + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Vehicule)) return false;
        Vehicule v = (Vehicule) o;
        return immatriculation.equals(v.immatriculation);
    }

    @Override
    public int hashCode() { return immatriculation.hashCode(); }
}
