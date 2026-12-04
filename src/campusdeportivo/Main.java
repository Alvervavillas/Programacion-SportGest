package campusdeportivo;

public class Main {
    public static void main(String[] args) {
        
        System.out.println("Instalaciones:");
        Instalacion p1 = new Instalacion();
        System.out.println(p1.mostrarInformacion());
        System.out.println("-------------------");
        Instalacion p2 = new Instalacion();
        System.out.println(p2.mostrarInformacion());
        System.out.println("-------------------");
        Instalacion p3 = new Instalacion();
        System.out.println(p3.mostrarInformacion());
        System.out.println("-------------------");
    }
}
