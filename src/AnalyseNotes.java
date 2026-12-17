import java.util.Scanner;

public class AnalyseNotes {

    // ---------- Question 2 : les méthodes static ----------

    // Moyenne = somme des notes / nombre de notes
    static double moyenne(double[] notes) {
        double somme = 0;
        for (double n : notes) {
            somme += n;
        }
        return somme / notes.length;
    }

    // Plus grande note
    static double max(double[] notes) {
        double max = notes[0];
        for (double n : notes) {
            if (n > max) {
                max = n;
            }
        }
        return max;
    }

    // Plus petite note
    static double min(double[] notes) {
        double min = notes[0];
        for (double n : notes) {
            if (n < min) {
                min = n;
            }
        }
        return min;
    }

    // Combien de notes sont strictement inférieures à la moyenne
    static int nbNotesSousLaMoyenne(double[] notes) {
        double moy = moyenne(notes);
        int compteur = 0;
        for (double n : notes) {
            if (n < moy) {
                compteur++;
            }
        }
        return compteur;
    }

    // ---------- Question 3 : la mention ----------

    static String mention(double moy) {
        if (moy >= 16) {
            return "Très bien";
        } else if (moy >= 14) {
            return "Bien";
        } else if (moy >= 12) {
            return "Assez bien";
        } else if (moy >= 10) {
            return "Passable";
        } else {
            return "Ajourné";
        }
    }

    // ---------- Question 1 : saisie sécurisée ----------

    // Redemande tant que la note n'est pas un nombre entre 0 et 20
    static double lireNote(Scanner sc, int numero) {
        while (true) {
            System.out.print("Note " + numero + " : ");
            String texte = sc.nextLine().trim().replace(',', '.'); // accepte 12,5 et 12.5
            try {
                double note = Double.parseDouble(texte);
                if (note >= 0 && note <= 20) {
                    return note;
                }
                System.out.println("Erreur : la note doit être comprise entre 0 et 20.");
            } catch (NumberFormatException e) {
                System.out.println("Erreur : tapez un nombre (exemple : 13.5).");
            }
        }
    }

    // Redemande tant que le nombre de notes n'est pas un entier positif
    static int lireNombreDeNotes(Scanner sc) {
        while (true) {
            System.out.print("Nombre de notes : ");
            String texte = sc.nextLine().trim();
            try {
                int n = Integer.parseInt(texte);
                if (n > 0) {
                    return n;
                }
                System.out.println("Erreur : il faut au moins une note.");
            } catch (NumberFormatException e) {
                System.out.println("Erreur : tapez un nombre entier.");
            }
        }
    }

    // ---------- Programme principal ----------

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int nb = lireNombreDeNotes(sc);
        double[] notes = new double[nb];

        for (int i = 0; i < nb; i++) {
            notes[i] = lireNote(sc, i + 1);
        }

        // Question 4 : le bilan
        double moy = moyenne(notes);
        System.out.println();
        System.out.println("===== BILAN =====");
        System.out.printf("Moyenne : %.2f%n", moy);
        System.out.printf("Note maximale : %.2f%n", max(notes));
        System.out.printf("Note minimale : %.2f%n", min(notes));
        System.out.println("Notes sous la moyenne : " + nbNotesSousLaMoyenne(notes));
        System.out.println("Mention : " + mention(moy));

        sc.close();
    }

    /*
     * Question 5 : gérer plusieurs étudiants, quelles difficultés ?
     *
     * 1. Il faudrait un tableau à deux dimensions (double[][]) : peu lisible.
     * 2. On ne sait plus à quel étudiant appartient chaque note (il faut aussi le nom).
     * 3. Chaque étudiant peut avoir un nombre de notes différent.
     * 4. Le code se répète (une moyenne, une mention... par étudiant).
     *
     * Solution en programmation orientée objet : créer une classe Etudiant
     * (attributs : nom, notes[] ; méthodes : moyenne(), mention()...)
     * et stocker les étudiants dans une ArrayList<Etudiant>.
     */
}