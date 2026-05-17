package poo;

import unidad3.Equipo;
import unidad3.GestorSorteo;
import unidad3.SorteoException;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.util.InputMismatchException;

/**
 * Clase principal de ejecución del sistema de sorteos.
 */
public class PruebaSorteo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GestorSorteo gestor = new GestorSorteo();
        List<Equipo> equiposIniciales = new ArrayList<>();

        try {
        	System.out.println("       UNIVERSIDAD POLITECNICA SALESIANA  (Sergio Guncay)");
            System.out.println("SELECCIONE LA ETAPA (1=Octavos, 2=Cuartos, 3=Semifinales, 4=Final):");
            int opcion = sc.nextInt();
            sc.nextLine(); 

            int numEquipos = 0;
            switch (opcion) {
                case 1: numEquipos = 16; break;
                case 2: numEquipos = 8; break;
                case 3: numEquipos = 4; break;
                case 4: numEquipos = 2; break;
                default: 
                    throw new SorteoException("Error: Opción de etapa inválida. Debe seleccionar entre 1 y 4.");
            }

            System.out.println("Ingrese los nombres de los equipos:");
            for (int i = 1; i <= numEquipos; i++) {
                System.out.print("Equipo " + i + ": ");
                String nombre = sc.nextLine();
                
                // Validación para evitar cadenas vacías o espacios en blanco
                if (nombre == null || nombre.trim().isEmpty()) {
                    throw new SorteoException("Error: El nombre del equipo " + i + " no puede estar vacío.");
                }
                equiposIniciales.add(new Equipo(nombre.trim()));
            }

            // Flujo en cascada para procesar el torneo desde la etapa seleccionada
            List<Equipo> actuales = equiposIniciales;
            
            if (numEquipos >= 16) actuales = gestor.realizarSorteoTorneo(actuales, "Octavos de Final");
            if (numEquipos >= 8)  actuales = gestor.realizarSorteoTorneo(actuales, "Cuartos de Final");
            if (numEquipos >= 4)  actuales = gestor.realizarSorteoTorneo(actuales, "Semifinal");
            if (numEquipos >= 2)  gestor.realizarSorteoTorneo(actuales, "Final");

        } catch (SorteoException e) {
            // Captura controlada de las excepciones del negocio
            System.out.println(e.getMessage());
        } catch (InputMismatchException e) {
            // Control de errores de tipos de datos al usar el teclado
            System.out.println("Error crítico: Debe ingresar un número entero válido para la opción.");
        } catch (Exception e) {
            System.out.println("Ocurrió un error inesperado en el sistema: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}