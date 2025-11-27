package model;

public abstract class Ouvrier {
    protected String nom;
    protected String matricule;
    protected String specialite;
    protected int dureeContratMonths;
    protected double salaireHoraire;
    protected double salaireMensuel;
    protected double heuresTravail;

    public Ouvrier() {}

    public Ouvrier(String nom, String matricule, String specialite,
                   int dureeContratMonths, double salaireHoraire, double heuresTravail) {
        this.nom = nom;
        this.matricule = matricule;
        this.specialite = specialite;
        this.dureeContratMonths = dureeContratMonths;
        this.salaireHoraire = salaireHoraire;
        this.heuresTravail = heuresTravail;
        calculerSalaire();
    }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getMatricule() { return matricule; }
    public void setMatricule(String matricule) { this.matricule = matricule; }

    public String getSpecialite() { return specialite; }
    public void setSpecialite(String specialite) { this.specialite = specialite; }

    public int getDureeContratMonths() { return dureeContratMonths; }
    public void setDureeContratMonths(int dureeContratMonths) { this.dureeContratMonths = dureeContratMonths; }

    public double getSalaireHoraire() { return salaireHoraire; }
    public void setSalaireHoraire(double salaireHoraire) { this.salaireHoraire = salaireHoraire; calculerSalaire(); }

    public double getSalaireMensuel() { return salaireMensuel; }

    public double getHeuresTravail() { return heuresTravail; }
    public void setHeuresTravail(double heuresTravail) { this.heuresTravail = heuresTravail; calculerSalaire(); }

    public void calculerSalaire() {
        // salaireMensuel = salaireHoraire * heuresTravail (approximation)
        this.salaireMensuel = this.salaireHoraire * this.heuresTravail;
    }

    public void afficherSalaire() {
        System.out.printf("Matricule: %s | Nom: %s | Salaire horaire: %.2f | Heures: %.2f | Salaire mensuel: %.2f%n",
                matricule, nom, salaireHoraire, heuresTravail, salaireMensuel);
    }

    public void changerSalaire(double nouveauSalaireHoraire) {
        setSalaireHoraire(nouveauSalaireHoraire);
    }

    public void renouvelerContrat(int moisSupplementaires) {
        this.dureeContratMonths += moisSupplementaires;
    }

    public void resilierContrat() {
        this.dureeContratMonths = 0;
    }

    // Méthode abstraite pour afficher détails spécifiques
    public abstract void afficherDetails();
}
