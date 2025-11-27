package model;

import java.util.List;

public class Plombier extends Ouvrier {
    private List<String> materiauxTravail;
    private List<String> equipement;
    private List<String> pieces;

    public Plombier() {}

    public Plombier(String nom, String matricule, String specialite,
                    int dureeContratMonths, double salaireHoraire, double heuresTravail,
                    List<String> materiauxTravail, List<String> equipement, List<String> pieces) {
        super(nom, matricule, specialite, dureeContratMonths, salaireHoraire, heuresTravail);
        this.materiauxTravail = materiauxTravail;
        this.equipement = equipement;
        this.pieces = pieces;
    }

    public List<String> getMateriauxTravail() { return materiauxTravail; }
    public void setMateriauxTravail(List<String> materiauxTravail) { this.materiauxTravail = materiauxTravail; }

    public List<String> getEquipement() { return equipement; }
    public void setEquipement(List<String> equipement) { this.equipement = equipement; }

    public List<String> getPieces() { return pieces; }
    public void setPieces(List<String> pieces) { this.pieces = pieces; }

    public void installationCanalisation() {
        System.out.println(nom + " installe une canalisation.");
    }

    public void reparerFuite() {
        System.out.println(nom + " répare une fuite.");
    }

    public void installationSanitaire() {
        System.out.println(nom + " installe un équipement sanitaire.");
    }

    @Override
    public void afficherDetails() {
        System.out.printf("Plombier [%s] Matricule: %s | Specialite: %s%n",
                nom, matricule, specialite);
    }
}
