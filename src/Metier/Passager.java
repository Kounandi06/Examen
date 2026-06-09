package Metier;

public class Passager {

    private int id;

    private String nom;

    private String prenom;

    private String telephone;

    private String email;

    public Passager(int id, String nom, String prenom,

                    String telephone, String email) {

        this.id = id;

        this.nom = nom;

        this.prenom = prenom;

        this.telephone = telephone;

        this.email = email;

    }

    public void afficherInfos() {

        System.out.println("Metier.Passager : "

                + prenom + " " + nom);

    }

}
