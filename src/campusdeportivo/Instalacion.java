package campusdeportivo;

public class Instalacion {

    static private int IVA = 21;
    static private int numeroInstalaciones;

    private String nombre;
    private String tipo;
    private int precioHora;
    private boolean disponible;
    
    public Instalacion(String nombre, String tipo, int precioHora) {
    this.nombre = nombre;
    this.tipo = tipo;
    this.precioHora = precioHora;
}

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void setPrecioHora(int precioHora) {
        if (precioHora <= 0) {
            this.precioHora = 0;
        } else {
            this.precioHora = precioHora;
        }
    }

    public static int getIVA() {
        return IVA;
    }

    public static void setIVA(int IVA) {
        Instalacion.IVA = IVA;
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

    public String mostrarInformacion() {
        return "Instalacion: " + nombre + "\nTipo = " + tipo + "\nPrecio por hora: " + precioHora + "\nDisponibilidad: " + disponible;
    }
    
}
