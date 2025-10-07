package sem6;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;


public class Alquiler {
    private Camara camaraAlquilada;
    private Cliente cliente;
    private LocalDate fechaPrestamo;
    private LocalDate fechaMaximaDevolucion; 
    private LocalDate fechaDevolucionReal;
    private boolean enMorosidad;

    
    public Alquiler(Camara camara, Cliente cliente) throws IllegalStateException {
        
        
        if (!cliente.puedeAlquilar()) {
            throw new IllegalStateException("Error: El cliente no puede alquilar (penalizado o ya tiene una cámara).");
        }
        if (!camara.estaDisponible()) {
            throw new IllegalStateException("Error: La cámara no está disponible.");
        }
        
        
        this.camaraAlquilada = camara;
        this.cliente = cliente;
        this.fechaPrestamo = LocalDate.now();
        this.fechaMaximaDevolucion = this.fechaPrestamo.plusDays(8); 
        this.enMorosidad = false;

        
        camara.setDisponible(false);
        cliente.setAlquilerActual(this);

        System.out.println("\n--- ALQUILER REGISTRADO ---");
        System.out.println("Cámara: " + camara.getModelo()); 
        System.out.println("Cliente: " + cliente.getNombre()); 
        System.out.println("Fecha Máxima de Devolución: " + fechaMaximaDevolucion);
    }
    
    
    public boolean procesarDevolucion(LocalDate fechaDevolucion) {
        this.fechaDevolucionReal = fechaDevolucion;
        
        
        if (fechaDevolucion.isAfter(fechaMaximaDevolucion)) {
            this.enMorosidad = true;
            System.out.println("\n*** DEVOLUCIÓN TARDÍA (MOROSIDAD) ***");
            System.out.println("La cámara se devolvió " + ChronoUnit.DAYS.between(fechaMaximaDevolucion, fechaDevolucion) + " días tarde.");
            
            
            this.cliente.aplicarPenalizacion();
            
            finalizarAlquiler();
            return false; 
        } 
        
        
        System.out.println("\n--- DEVOLUCIÓN A TIEMPO ---");
        finalizarAlquiler();
        return true; 
    }
    
    
    private void finalizarAlquiler() {
        this.camaraAlquilada.setDisponible(true); 
        this.cliente.setAlquilerActual(null);     
    }

    
    public LocalDate getFechaMaximaDevolucion() {
        return fechaMaximaDevolucion;
    }
}