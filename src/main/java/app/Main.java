package app;

import model.*;
import persistence.OuvrierRepository;
import service.OuvrierService;
import util.InputUtil;

import java.util.List;
import java.util.Optional;

public class Main {
    private static final String DATA_FILE = "ouvriers.json";

    public static void main(String[] args) {
        OuvrierRepository repo = new OuvrierRepository(DATA_FILE);
        OuvrierService service = new OuvrierService(repo);

        System.out.println("=== Gestion des ouvriers - Atelier 05 ===");

        boolean running = true;
        while (running) {
            afficherMenu();
            String choix = InputUtil.nextLine("Choix");
            switch (choix) {
                case "1" -> lister(service);
                case "2" -> creer(service);
                case "3" -> modifier(service);
                case "4" -> supprimer(service);
                case "5" -> {
                    service.save();
                    System.out.println("Données sauvegardées. Au revoir.");
                    running = false;
                }
                default -> System.out.println("Choix invalide.");
            }
        }
    }

    private static void afficherMenu() {
        System.out.println("\nMenu:");
        System.out.println("1. Lister tous les ouvriers");
        System.out.println("2. Créer un ouvrier");
        System.out.println("3. Modifier un ouvrier");
        System.out.println("4. Supprimer un ouvrier");
        System.out.println("5. Quitter");
    }

    private static void lister(OuvrierService service) {
        List<Ouvrier> list = service.getAll();
        if (list.isEmpty()) {
            System.out.println("Aucun ouvrier enregistré.");
            return;
        }
        System.out.println("Liste des ouvriers:");
        for (Ouvrier o : list) {
            o.afficherDetails();
            o.afficherSalaire();
        }
    }

    private static void creer(OuvrierService service) {
        System.out.println("Créer un ouvrier. Choisissez le type: 1-Macon 2-Menuisier 3-Electricien 4-Plombier");
        String type = InputUtil.nextLine("Type");
        String nom = InputUtil.nextLine("Nom");
        String matricule = InputUtil.nextLine("Matricule");
        String specialite = InputUtil.nextLine("Specialite");
        int duree = InputUtil.nextInt("Duree contrat (mois)");
        double salaireHoraire = InputUtil.nextDouble("Salaire horaire");
        double heures = InputUtil.nextDouble("Heures travail par mois");

        Ouvrier ouvrier = switch (type) {
            case "1" -> new Macon(nom, matricule, specialite, duree, salaireHoraire, heures,
                    InputUtil.nextList("Outils"), InputUtil.nextList("Materiaux"), InputUtil.nextList("Engins"));
            case "2" -> new Menuisier(nom, matricule, specialite, duree, salaireHoraire, heures,
                    InputUtil.nextList("Machines utilisees"), InputUtil.nextLine("Atelier"), InputUtil.nextList("Outils"));
            case "3" -> new Electricien(nom, matricule, specialite, duree, salaireHoraire, heures,
                    InputUtil.nextList("Outils"), InputUtil.nextLine("Types installation"), InputUtil.nextInt("Stock materiel"));
            case "4" -> new Plombier(nom, matricule, specialite, duree, salaireHoraire, heures,
                    InputUtil.nextList("Materiaux travail"), InputUtil.nextList("Equipement"), InputUtil.nextList("Pieces"));
            default -> {
                System.out.println("Type invalide. Annulation.");
                yield null;
            }
        };

        if (ouvrier != null) {
            boolean ok = service.create(ouvrier);
            System.out.println(ok ? "Ouvrier créé et sauvegardé." : "Erreur: matricule déjà existant ou sauvegarde échouée.");
        }
    }

    private static void modifier(OuvrierService service) {
        String matricule = InputUtil.nextLine("Matricule de l'ouvrier à modifier");
        Optional<Ouvrier> opt = service.findByMatricule(matricule);
        if (opt.isEmpty()) {
            System.out.println("Ouvrier non trouvé.");
            return;
        }
        Ouvrier exist = opt.get();
        System.out.println("Ouvrier trouvé:");
        exist.afficherDetails();
        exist.afficherSalaire();

        System.out.println("Saisir nouvelles valeurs (laisser vide pour conserver):");
        String nom = InputUtil.nextLine("Nom (" + exist.getNom() + ")");
        if (!nom.isEmpty()) exist.setNom(nom);
        String specialite = InputUtil.nextLine("Specialite (" + exist.getSpecialite() + ")");
        if (!specialite.isEmpty()) exist.setSpecialite(specialite);

        String salaireStr = InputUtil.nextLine("Salaire horaire (" + exist.getSalaireHoraire() + ")");
        if (!salaireStr.isEmpty()) {
            try {
                double s = Double.parseDouble(salaireStr);
                exist.changerSalaire(s);
            } catch (NumberFormatException e) {
                System.out.println("Valeur salaire invalide, conservée.");
            }
        }

        String heuresStr = InputUtil.nextLine("Heures travail (" + exist.getHeuresTravail() + ")");
        if (!heuresStr.isEmpty()) {
            try {
                double h = Double.parseDouble(heuresStr);
                exist.setHeuresTravail(h);
            } catch (NumberFormatException e) {
                System.out.println("Valeur heures invalide, conservée.");
            }
        }

        boolean ok = service.update(matricule, exist);
        System.out.println(ok ? "Ouvrier mis à jour." : "Erreur lors de la mise à jour.");
    }

    private static void supprimer(OuvrierService service) {
        String matricule = InputUtil.nextLine("Matricule de l'ouvrier à supprimer");
        boolean ok = service.delete(matricule);
        System.out.println(ok ? "Ouvrier supprimé." : "Ouvrier non trouvé ou erreur.");
    }
}
