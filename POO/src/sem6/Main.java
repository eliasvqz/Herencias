package sem6;

import java.time.LocalDate;


public class Main {
    public static void main(String[] args) {
        
        
        
        Cliente estudiante1 = new Cliente("24858972", "Elias Vasquez");
        Cliente estudiante2 = new Cliente("65432100", "Lorena Cordero");
        
        Camara camaraA = new Camara("CANON-F1", "Canon F-1");
        Camara camaraB = new Camara("NIKON-FM2", "Nikon FM2");
        
        
        Alquiler a1 = null; 
        Alquiler a2 = null;

        
        try {
            System.out.println("--- PRUEBA 1: DEVOLUCIÓN A TIEMPO ---");

            a1 = new Alquiler(camaraA, estudiante1);
            

            LocalDate fechaDevolucionExitosa = a1.getFechaMaximaDevolucion().minusDays(3); 
            
            
            a1.procesarDevolucion(fechaDevolucionExitosa);
            
        } catch (IllegalStateException e) {
            System.err.println(e.getMessage());
        }

       
        try {
            System.out.println("\n\n--- PRUEBA 2: MOROSIDAD Y PENALIZACIÓN ---");
            
            a2 = new Alquiler(camaraB, estudiante2);

            
            LocalDate fechaDevolucionTardia = a2.getFechaMaximaDevolucion().plusDays(2); 

            
            a2.procesarDevolucion(fechaDevolucionTardia);
            
        } catch (IllegalStateException e) {
            System.err.println(e.getMessage());
        }

        
        try {
            System.out.println("\n\n--- PRUEBA 3: INTENTO DE ALQUILER PENALIZADO ---");
            System.out.println("Intento de alquiler por Lorena Cordero (penalizada)...");
           
            new Alquiler(camaraA, estudiante2); 
            
        } catch (IllegalStateException e) {
            System.err.println(e.getMessage());
        }
    }
}