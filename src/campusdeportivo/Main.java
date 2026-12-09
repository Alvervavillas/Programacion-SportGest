package campusdeportivo;

public class Main {

    public static void main(String[] args) {

        Instalacion padel1 = new Instalacion("Pista 1", "Pádel", 12);
        System.out.println(padel1.mostrarInformacion());
        System.out.println("-------------------");

        Instalacion padel2 = new Instalacion("pista 2","padel",12);
        System.out.println(padel2.mostrarInformacion());
        System.out.println("-------------------");

    }
}
