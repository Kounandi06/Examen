package Metier;

public class Aeroport   {

    private int id;

    private String nom;

    private String ville;

    private String pays;

    public Aeroport(int id, String nom, String ville, String pays) {

        this.id = id;

        this.nom = nom;

        this.ville = ville;

        this.pays = pays;

    }

    public int getId() { return id; }

    public String getNom() { return nom; }

    public String getVille() { return ville; }

    public String getPays() { return pays; }

    public void setId(int id) { this.id = id; }

    public void setNom(String nom) { this.nom = nom; }

    public void setVille(String ville) { this.ville = ville; }

    public void setPays(String pays) { this.pays = pays; }

    public void afficherInfos() {

        System.out.println("Aéroport : " + nom + ", " + ville + ", " + pays);

    }

}

