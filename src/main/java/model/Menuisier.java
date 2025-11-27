package model;

import java.util.List;

public class Menuisier extends Ouvrier {
    private List<String> machinesUtilisees;
    private String atelier;
    private List<String> outils;

    public Menuisier() {}

    public Menuisier(String nom, String matricule, String specialite,
                     int dureeContratMonths, double salaireHoraire, double heuresTravail,
                     List<String> machinesUtilisees, String atelier, List<String> outils) {
        super(nom, matricule, specialite, dureeContratMonths, salaireHoraire, heuresTravail);
        this.machinesUtilisees = machinesUtilisees;
        this.atelier = atelier;
        this.outils = outils;
    }

    public List<String> getMachinesUtilisees() { return machinesUtilisees; }
    public void setMachinesUtilisees(List<String> machinesUtilisees) { this.machinesUtilisees = machinesUtilisees; }

    public String getAtelier() { return atelier; }
    public void setAtelier(String atelier) { this.atelier = atelier; }

    public List<String> getOutils() { return outils; }
    public void setOutils(List<String> outils) { this.outils = outils; }

    public void decouperMateriaux() {
        System.out.println(nom + " découpe des matériaux.");
    }

    public void assemblerPieces() {
        System.out.println(nom + " assemble des pièces.");
    }

    public void poncerSurfaces() {
        System.out.println(nom + " ponce des surfaces.");
    }

    public void fabriquerMeuble() {
        System.out.println(nom + " fabrique un meuble.");
    }

    @Override
    public void afficherDetails() {
        System.out.printf("Menuisier [%s] Matricule: %s | Atelier: %s | Specialite: %s%n",
                nom, matricule, atelier, specialite);
    }
}
