package sem6;

import java.time.LocalDate;

// Superclase que maneja la identidad básica de cualquier objeto en el sistema.
public class EntidadBase {
    // Atributos comunes (protected para ser accesibles por las subclases)
    protected String id; 
    protected LocalDate fechaCreacion; 

    /**
     * Constructor de la Superclase.
     * Siempre debe ser llamado por las subclases.
     * @param id El identificador único del objeto.
     */
    public EntidadBase(String id) {
        this.id = id;
        this.fechaCreacion = LocalDate.now();
        System.out.println("-> EntidadBase: Objeto con ID " + id + " inicializado.");
    }
    
    // Método común compartido
    public String obtenerDetalleCreacion() {
        return "ID único: " + this.id + ", Registrado el: " + this.fechaCreacion;
    }
}