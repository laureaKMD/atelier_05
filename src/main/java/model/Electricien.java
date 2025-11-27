package model;

import java.util.List;

public class Electricien extends Ouvrier {
    private List<String> outils;
    private String typesInstallation;
    private int stockMateriel;

    public Electricien() {}

    public Electricien(String nom, String matricule, String specialite,
                       int dureeContratMonths, double salaireHoraire, double heuresTravail,
                       List<String> outils, String typesInstallation, int stockMateriel) {
        super(nom, matricule, specialite, dureeContratMonths, salaireHoraire, heuresTravail);
        this.outils = outils;
        this.typesInstallation = typesInstallation;
        this.stockMateriel = stockMateriel;
    }

    public List<String> getOutils() { return outils; }
    public void setOutils(List<String> outils) { this.outils = outils; }

    public String getTypesInstallation() { return typesInstallation; }
    public void setTypesInstallation(String typesInstallation) { this.typesInstallation = typesInstallation; }

    public int getStockMateriel() { return stockMateriel; }
    public void setStockMateriel(int stockMateriel) { this.stockMateriel = stockMateriel; }

    public void testerInstallation() {
        System.out.println(nom + " teste une installation.");
    }

    public void intervenirPanne() {
        System.out.println(nom + " intervient sur une panne.");
    }

    public void mettreSousTension() {
        System.out.println(nom + " met sous tension.");
    }

    @Override
    public void afficherDetails() {
        System.out.printf("Electricien [%s] Matricule: %s | Types installation: %s | Stock: %d%n",
                nom, matricule, typesInstallation, stockMateriel);
    }
}
