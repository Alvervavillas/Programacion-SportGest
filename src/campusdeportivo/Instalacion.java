package campusdeportivo;

public class Instalacion {

    final private int IVA = 21;
    static private int numeroInstalaciones;

    private String nombre;
    private String tipo;
    private double precioHora;
    private boolean disponible;
    
    public Instalacion(String nombre, String tipo, double precioHora) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.precioHora = precioHora;
        numeroInstalaciones++;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    
    public void setPrecioHora(double precioHora) {
        if (precioHora <= 0) {
            this.precioHora = 0;
        } else {
            this.precioHora = precioHora;
        }
    }

    public static int getNumeroInstalaciones() {
        return numeroInstalaciones;
    }

    public static void setNumeroInstalaciones(int numeroInstalaciones) {
        Instalacion.numeroInstalaciones = numeroInstalaciones;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public void setDisponibilidad(boolean disponible) {
        this.disponible = disponible;
    }
    
     public double getPrecioHora() {
        return precioHora;
    }
    
    public static void cambiarDisponibilidad(boolean disponible){
        
    }

    public String mostrarInformacion() {
        return "Instalacion: " + nombre + "\nTipo = " + tipo + "\nPrecio por hora: " + precioHora + "\nDisponibilidad: " + disponible;
    }
    
}
