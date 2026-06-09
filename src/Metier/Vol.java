package Metier;

import java.util.Date;

public class Vol {

    private String numeroVol;

    private Date dateDepart;

    private String heureDepart;

    private String heureArrive;

    private double prix;

    private Aeroport depart;

    private Aeroport arrivee;

    private Avion avion;

    public Vol(String numeroVol, Date dateDepart,

               String heureDepart, String heureArrive,

               double prix, Aeroport depart,

               Aeroport arrivee, Avion avion) {

        this.numeroVol = numeroVol;

        this.dateDepart = dateDepart;

        this.heureDepart = heureDepart;

        this.heureArrive = heureArrive;

        this.prix = prix;

        this.depart = depart;

        this.arrivee = arrivee;

        this.avion = avion;

    }

    public void afficherVol() {

        System.out.println("Metier.Vol : " + numeroVol);

        System.out.println("Départ : " + depart.getNom());

        System.out.println("Arrivée : " + arrivee.getNom());

        System.out.println("Prix : " + prix);

    }

}