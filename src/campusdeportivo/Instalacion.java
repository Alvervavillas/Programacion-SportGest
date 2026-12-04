package campusdeportivo;

public class Instalacion {
    static private int IVA = 21;
    static private int numeroInstalaciones;
    
    public String nombre;
    public String tipo;
    public int hora;
    public boolean disponible;

    public float calcularPrecio(int hora) {
        float precio = 15;
        return ((precio * hora)/21);
    }
    
    public boolean cambiarDisponibilidad(boolean disponible){
        return disponible = false; 
    }

    public String mostrarInformacion() {
        return "Instalacion: " + nombre + "\nTipo = " + tipo + "\nPrecio por hora: " + calcularPrecio(hora) + "\nDisponibilidad: " + disponible;
    }

}
