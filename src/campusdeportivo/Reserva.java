package campusdeportivo;

import java.time.LocalDate;
import java.time.LocalTime;

public class Reserva {

    private String codigo;
    private String nombreCliente;

    private LocalDate fecha;
    private LocalTime horaInicio;
    private int duracion;

    public Reserva(String nombreCliente, LocalDate fecha, LocalTime horaInicio, int duracion) {
        this.codigo = codigo+1;
        this.nombreCliente = nombreCliente;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.duracion = duracion;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }
    
    public String getNombreClienteMayus() {
        return nombreCliente.toUpperCase();
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public LocalTime getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(LocalTime horaInicio) {
        this.horaInicio = horaInicio;
    }

    public LocalTime getHoraFin(LocalTime horaInicio, int duracion) {
        return horaInicio.plusHours(duracion);
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public static double calcularPrecio(int duracion, double PrecioHora) {
        return (PrecioHora * duracion);
    }

    public String mostrarInformacion() {
        return "Reserva: " + codigo + "\nCliente = " + nombreCliente + "\nFecha: " + fecha + "\nTiempo: " + horaInicio + "-" + getHoraFin(horaInicio, duracion) + "\nDuracion: " + duracion;
    }
}
