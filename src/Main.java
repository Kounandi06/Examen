import Metier.Aeroport;
import Metier.Avion;
import Metier.Vol;

import java.util.Date;

public class Main {

    public static void main(String[] args) {

        Aeroport a1 = new Aeroport(1,

                "IATA", "Antananarivo", "Madagascar");

        Aeroport a2 = new Aeroport(2,

                "Modibo Keita", "Bamako", "Mali");

        Avion avion = new Avion(1,

                "Boeing 737", 180);

        Vol vol = new Vol(

                "ML001",

                new Date(),

                "06:00",
                "16:30",

                300000,

                a1,

                a2,

                avion

        );

        vol.afficherVol();

    }

}

