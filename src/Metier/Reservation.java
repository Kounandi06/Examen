package Metier;

import java.util.Date;

    public class Reservation {

        private int numeroReservation;

        private Date dateReservation;

        private String statut;

        private Vol vol;

        private Passager passager;

        public Reservation(int numeroReservation,

                           Date dateReservation,

                           Vol vol,

                           Passager passager) {

            this.numeroReservation = numeroReservation;

            this.dateReservation = dateReservation;

            this.vol = vol;

            this.passager = passager;

            this.statut = "En attente";

        }

        public void confirmer() {

            statut = "Confirmée";

        }

        public void annuler() {

            statut = "Annulée";

        }

        public void afficherReservation() {

            System.out.println("Réservation N° "

                    + numeroReservation);

            System.out.println("Statut : " + statut);

        }

    }

