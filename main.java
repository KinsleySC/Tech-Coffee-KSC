import java.util.Scanner;

public class main {
    private double monnayeur;
    private double caisse;
    private int gobelets;
    private int eau;
    private int grains;
    private int compteurCafes;

    public main() {
        this.monnayeur = 0;
        this.caisse = 0;
        this.gobelets = 10;
        this.eau = 100;
        this.grains = 50;
        this.compteurCafes = 0;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        main machine = new main();
        while (true) {
            machine.afficherEtat();
            machine.menu(sc);
        }
    }
    private void afficherEtat() {
        System.out.println("ETAT : EAU: " + eau + "cl | GRAINS: " + grains
            + "g | GOBELETS: " + gobelets + " | CREDIT : " + monnayeur + "€ | PANNES : "
            + (compteurCafes >= 5 ? "Machine entartrée" : "OK"));
    }
    private void menu(Scanner sc) {
        System.out.println("\n--- MENU ---");
        System.out.println("1. Ajouter du crédit");
        System.out.println("2. Expresso (1.50€)");
        System.out.println("3. Allongé (2.00€)");
        System.out.println("4. MENU TECHNICIEN");
        System.out.println("5. Quitter");
        String choix = sc.nextLine();
        switch (choix) {
            case "1": ajouterCredit(sc); break;
            case "2": commanderCafe(1.50, 10, 10, 1); break;
            case "3": commanderCafe(2.00, 20, 10, 1); break;
            case "4": maintenance(); break;
            case "5": System.exit(0);
            default: System.out.println("Choix invalide !");
        }
    }
    private void ajouterCredit(Scanner sc) {
        System.out.print("Insérer montant : ");
        try {
            double montant = Double.parseDouble(sc.nextLine());
            if (montant > 0) monnayeur += montant;
            else System.out.println("Montant invalide");
        } catch (NumberFormatException e) {
            System.out.println("Entrée invalide");
        }
    }
    private void commanderCafe(double prix, int eauNeed, int grainsNeed, int gobeletsNeed) {
        if (compteurCafes >= 5) {
            System.out.println("ERREUR : Machine entartrée - Appelez le technicien");
            return;
        }
        if (monnayeur < prix) {
            System.out.println("Crédit insuffisant, ajoutez de la monnaie");
            return;
        }
        if (eau < eauNeed) { System.out.println("Plus d'eau !"); return; }
        if (grains < grainsNeed) { System.out.println("Plus de grains !"); return; }
        if (gobelets < gobeletsNeed) { System.out.println("Plus de gobelets !"); return; }
        eau -= eauNeed;
        grains -= grainsNeed;
        gobelets -= gobeletsNeed;
        monnayeur -= prix;
        caisse += prix;
        compteurCafes++;
        System.out.println("Votre café est prêt !");
    }
    private void maintenance() {
        System.out.println("Remise à neuf en cours...");
        eau = 100;
        grains = 50;
        gobelets = 10;
        compteurCafes = 0;
        System.out.println("Machine prête.");
    }
}
