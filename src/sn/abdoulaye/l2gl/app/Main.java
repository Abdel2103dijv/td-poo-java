package sn.abdoulaye.l2gl.app;

import sn.abdoulaye.l2gl.app.model.*;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== TEST HERITAGE ===");
        Personne p = new Etudiant("Ali", "ali@mail.com", "2024-001");
        System.out.println(p.identite());

        System.out.println("\n=== TEST CARTE ===");
        System.out.println(p.carte());

        System.out.println("\n=== TEST AFFICHABLE ===");
        Affichable[] elements = new Affichable[2];
        elements[0] = new Etudiant("Ali","a@mail","2024-001");
        elements[1] = new Module("POO","Programmation Objet");

        for (Affichable a : elements) {
            System.out.println(a.afficher());
        }

        System.out.println("\n=== TEST NOTE ===");
        Etudiant e = new Etudiant("Ali","a@mail","2024-001");
        Module m = new Module("POO","Prog Objet");

        Note n1 = new Note(e,m,8);
        Note n2 = new Note(e,m,15);

        System.out.println(n1.mention());
        System.out.println(n2.mention());
        System.out.println("equals notes: " + n1.equals(n2));

        System.out.println("\n=== TEST DUO ===");
        Duo<Module,Double> d1 = new Duo<>(m,15.0);
        Duo<String,Etudiant> d2 = new Duo<>("cle", e);
        System.out.println(d1);
        System.out.println(d2);

        System.out.println("\n=== TEST TABLEAUX UTILS ===");
        Etudiant[] tabE = {e};
        System.out.println(TableauxUtils.indexOf(tabE, e));

        System.out.println("\n=== TEST REGISTRE ===");
        Registre<Etudiant> reg = new Registre<>(10);
        reg.ajouter(e);

        Etudiant e2 = new Etudiant("Ali2","b@mail","2024-002");
        reg.ajouter(e2);

        System.out.println(reg.chercherParId("2024-001").getNom());
        System.out.println("taille registre: " + reg.taille());
    }
}