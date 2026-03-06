package sn.abdoulaye.l2gl.app.model;

import java.util.Objects;

public class Note {

    private final Etudiant etudiant;
    private final Module module;
    private double valeur;

    public Note(Etudiant etudiant, Module module, double valeur) {
        if (etudiant == null || module == null)
            throw new IllegalArgumentException("Null interdit");
        setValeur(valeur);
        this.etudiant = etudiant;
        this.module = module;
    }

    public void setValeur(double v) {
        if (v < 0 || v > 20)
            throw new IllegalArgumentException("Note hors 0..20");
        this.valeur = v;
    }

    public boolean estValidee() {
        return valeur >= 10;
    }

    public String mention() {
        if (valeur < 10) return "Ajourné";
        if (valeur < 12) return "Passable";
        if (valeur < 14) return "Assez bien";
        if (valeur < 16) return "Bien";
        return "Très bien";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Note)) return false;
        Note n = (Note) o;
        return etudiant.getMatricule().equals(n.etudiant.getMatricule())
            && module.getCode().equals(n.module.getCode());
    }

    @Override
    public int hashCode() {
        return Objects.hash(etudiant.getMatricule(), module.getCode());
    }
}