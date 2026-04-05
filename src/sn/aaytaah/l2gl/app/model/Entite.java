package sn.aaytaah.l2gl.app.model;

public abstract class Entite {

    private final Long id;

    protected Entite(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("ID invalide : doit être non null et > 0");
        }
        this.id = id;
    }

    public final Long getId() {
        return id;
    }

    public abstract String afficher();
}