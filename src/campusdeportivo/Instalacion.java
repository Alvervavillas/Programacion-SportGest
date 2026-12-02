package campusdeportivo;

public class Instalacion {
    static private int IVA = 21;
    static private int numeroInstalaciones;
    
    public String nombre;
    public String tipo;
    public int hora;
    public boolean disponible;

    public float calcularPrecio(int horas) {
        float precio = 15;
        return ((precio * horas)/21);
    }
    
    public boolean cambiarDisponibilidad(boolean disponible){
        return disponible = false; 
    }

    @Override
    public String toString() {
        return "Instalacion: " + nombre + "\nTipo = " + tipo + "\nPrecio por hora: " + calcularPrecio + "\nDisponibilidad: " + disponible;
    }

}
