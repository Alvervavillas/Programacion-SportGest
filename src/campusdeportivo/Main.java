package campusdeportivo;

public class Main {

    public static void main(String[] args) {

        Instalacion padel1 = new Instalacion(
                "Pista 1", "Pádel", 12
        );
        System.out.println(p1.mostrarInformacion());
        System.out.println("-------------------");

        
        Instalacion padel2 = new Instalacion(padel1);
        System.out.println(p2.mostrarInformacion());
        System.out.println("-------------------");

    }
}
