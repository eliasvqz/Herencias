package sem6;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;


public class Cliente extends EntidadBase { 
    private String nombre;
    private boolean penalizado;
    private LocalDate finPenalizacion;

    private Alquiler alquilerActual; 


    public Cliente(String cedula, String nombre) {

        super(cedula); 
        

        this.nombre = nombre;
        this.penalizado = false;

        this.alquilerActual = null; 
    }
    

    public boolean puedeAlquilar() {
        actualizarEstadoPenalizacion(); 

        return !this.penalizado && this.alquilerActual == null;
    }

    public void aplicarPenalizacion() {
        this.penalizado = true;
        this.finPenalizacion = LocalDate.now().plus(3, ChronoUnit.MONTHS); 
        System.out.println("-> Penalización de 3 meses aplicada a " + nombre + ". Sin servicio hasta: " + finPenalizacion);
    }
    
    private void actualizarEstadoPenalizacion() {
        if (this.penalizado && finPenalizacion != null && LocalDate.now().isAfter(finPenalizacion)) {
            this.penalizado = false;
            this.finPenalizacion = null;
            System.out.println("-> Cliente " + nombre + " ya no está penalizado. Servicio RESTABLECIDO.");
        }
    }

    public String getNombre() {
        return nombre;
    }
    
    public String getInfoCliente() {
        return "Nombre: " + this.nombre + " (" + obtenerDetalleCreacion() + ")";
    }

    public void setAlquilerActual(Alquiler alquiler) {
        this.alquilerActual = alquiler;
    }
}