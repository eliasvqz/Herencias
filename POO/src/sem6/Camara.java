package sem6;


public class Camara extends EntidadBase { 
    private String modelo;
    private boolean disponible; 


    public Camara(String idInventario, String modelo) {
        
        super(idInventario); 
        
        /
        this.modelo = modelo;
        this.disponible = true;
    }


    public boolean estaDisponible() {
        return disponible;
    }
    

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }


    public String getModelo() {
        return modelo; 
    }
    

    public void mostrarInfoCompleta() {
        System.out.println("Cámara " + this.modelo + " - " + obtenerDetalleCreacion());
    }
}