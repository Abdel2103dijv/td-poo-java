package sn.abdoulaye.l2gl.app.model;

@SuppressWarnings("unchecked")
public class Registre<T extends Identifiable> {

    private final T[] elements;
    private int taille;

    public Registre(int capacite) {
        elements = (T[]) new Identifiable[capacite];
    }

    public void ajouter(T e) {
        if (e == null)
            throw new IllegalArgumentException("Null interdit");

        if (chercherParId(e.identifiant()) != null)
            throw new IllegalArgumentException("Doublon identité");

        elements[taille++] = e;
    }

    public T chercherParId(String id) {
        for (int i=0;i<taille;i++) {
            if (elements[i].identifiant().equals(id))
                return elements[i];
        }
        return null;
    }

    public int taille() {
        return taille;
    }
}