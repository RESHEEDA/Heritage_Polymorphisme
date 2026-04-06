public class TestParking {
    public static void main (String[] args){
        Vehicule[] v = new Vehicule[4];

        v[0] = new Voiture ("777777/B/35", "Peugeot", 3);
        v[1] = new Voiture ("111111/C/18", "Mercedes", 5);
        v[2] = new Moto ("444444/A/72", "BMW", true);
        v[3] = new Camion ("444444/A/80", "FOX", 18.5);
        
        System.out.println("\nL'appele des deux fonctions (afficher, stationner)");
        for (int i = 0; i < 4; i++) {
            System.out.println("\nVehicule " + (i+1));
            v[i].afficher();
            v[i].stationner();
        }

        System.out.println("\nUniquement les vehicules du types Voiture ");
        for (int i = 0; i < 4; i++) {
            if (v[i] instanceof Voiture) {
                System.out.println("Voiture" + (i+1));
                v[i].afficher();
                v[i].stationner();
            }
        }

        System.out.println("\nL'execution du code suivant : ");
        System.out.println ("\tVehicule x = new Moto ('444444/A/72', 'BMW', true)");
        System.out.println ("\tVoiture v1 = (Voiture) x;");
        System.out.println ("Ce code pose : ERREUR ! Une Moto n'est pas une Voiture");

        System.out.println ("\nAlors, La version corrigee est :");
        Vehicule x = new Moto ("11C22", "Yamaha", true);
        if (x instanceof Voiture) {
            System.out.println("Downcasting reussi !");
        } else {
            System.out.println("Impossible de convertir une Moto en Voiture !");
        }
    }
}

