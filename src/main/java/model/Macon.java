package model;

import java.util.List;

public class Macon extends Ouvrier {
    private List<String> outils;
    private List<String> materiaux;
    private List<String> engins;

    public Macon() {}

    public Macon(String nom, String matricule, String specialite,
                 int dureeContratMonths, double salaireHoraire, double heuresTravail,
                 List<String> outils, List<String> materiaux, List<String> engins) {
        super(nom, matricule, specialite, dureeContratMonths, salaireHoraire, heuresTravail);
        this.outils = outils;
        this.materiaux = materiaux;
        this.engins = engins;
    }

    public List<String> getOutils() { return outils; }
    public void setOutils(List<String> outils) { this.outils = outils; }

    public List<String> getMateriaux() { return materiaux; }
    public void setMateriaux(List<String> materiaux) { this.materiaux = materiaux; }

    public List<String> getEngins() { return engins; }
    public void setEngins(List<String> engins) { this.engins = engins; }

    public void poserBriques() {
        System.out.println(nom + " pose des briques.");
    }

    public void coulerBeton() {
        System.out.println(nom + " coule du béton.");
    }

    public void construireMure() {
        System.out.println(nom + " construit un mur.");
    }

    @Override
    public void afficherDetails() {
        System.out.printf("Macon [%s] Matricule: %s | Specialite: %s | Duree contrat: %d mois%n",
                nom, matricule, specialite, dureeContratMonths);
    }
}
