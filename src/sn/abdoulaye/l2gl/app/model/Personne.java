package sn.abdoulaye.l2gl.app.model;

public abstract class Personne {

    private final String nom;
    private final String email;

    public Personne(String nom, String email) {
        if (nom == null || nom.trim().isEmpty()) {
            throw new IllegalArgumentException("Nom invalide");
        }
        if (email == null || email.trim().isEmpty() || !email.contains("@")) {
            throw new IllegalArgumentException("Email invalide");
        }
        this.nom = nom;
        this.email = email;
    }

    public String getNom() { return nom; }
    public String getEmail() { return email; }

    public String identite() {
        return nom + " (" + email + ")";
    }

    public abstract String role();

    public final String carte() {
        return "ROLE: " + role() + "\n"
             + "IDENTITE: " + identite() + "\n"
             + "CONTACT: " + email;
    }
}