package unidad3;

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

/**
 * Clase encargada de la lógica recursiva del sorteo y de la simulación de resultados.
 */
public class GestorSorteo {
    
    private Random random = new Random();

    /**
     * Coordina la etapa imprimiendo primero el sorteo completo y luego los resultados correspondientes.
     */
    public List<Equipo> realizarSorteoTorneo(List<Equipo> equipos, String nombreEtapa) {
        System.out.println("\n=============================================");
        System.out.println("        --- " + nombreEtapa + " ---");
        System.out.println("=============================================");
        
        // Mezcla aleatoria inicial de los equipos para el sorteo
        Collections.shuffle(equipos);
        
        // Lista temporal para almacenar los partidos emparejados de forma recursiva
        List<Partido> partidosEtapa = new ArrayList<>();
        
        // 1. Llamada al método recursivo para armar los partidos (Sorteo)
        generarSorteoRecursivo(equipos, partidosEtapa);
        
        // 2. Imprimir los partidos del sorteo que se acaban de generar
        System.out.println("--- PARTIDOS DEL SORTEO ---");
        for (Partido partido : partidosEtapa) {
            System.out.println("Partido: " + partido.getLocal() + " vs " + partido.getVisitante());
        }
        
        // 3. Simular y mostrar los resultados de esos partidos para definir quién avanza
        System.out.println("\n--- RESULTADOS DE LOS ENCUENTROS ---");
        List<Equipo> ganadores = new ArrayList<>();
        for (Partido partido : partidosEtapa) {
            Equipo ganador = simularResultado(partido);
            ganadores.add(ganador);
        }
        
        return ganadores;
    }

    /**
     * MÉTODO RECURSIVO: Divide el problema tomando de dos en dos los equipos de la lista 
     * y los agrupa en objetos de tipo Partido hasta vaciar la lista.
     */
    private void generarSorteoRecursivo(List<Equipo> lista, List<Partido> partidos) {
        // Caso Base: Si quedan menos de 2 equipos, la recursión termina
        if (lista.size() < 2) {
            return;
        }

        // Caso Recursivo: Extrae los dos primeros elementos de la lista desordenada
        Equipo local = lista.remove(0);
        Equipo visitante = lista.remove(0);
        
        // Almacena el emparejamiento en la lista de partidos
        partidos.add(new Partido(local, visitante));
        
        // Sigue dividiendo el problema de forma recursiva con los elementos restantes
        generarSorteoRecursivo(lista, partidos);
    }

    /**
     * Simula el marcador de un partido aplicando una restricción mediante un bucle do-while 
     * para asegurar que los goles del visitante nunca sean iguales a los del local.
     */
    private Equipo simularResultado(Partido partido) {
        int golesLocal = random.nextInt(5); // Genera goles entre 0 y 4
        int golesVisitante;

        // RESTRICCIÓN: Repite la generación de goles del visitante si dan el mismo número que el local
        do {
            golesVisitante = random.nextInt(5); 
        } while (golesLocal == golesVisitante);

        // Al salir del bucle, se garantiza que los marcadores son diferentes
        System.out.print(partido.getLocal() + " [" + golesLocal + "] vs [" + golesVisitante + "] " + partido.getVisitante());
        
        // Evaluación directa del ganador
        if (golesLocal > golesVisitante) {
            System.out.println(" -> Ganador: " + partido.getLocal());
            return partido.getLocal();
        } else {
            System.out.println(" -> Ganador: " + partido.getVisitante());
            return partido.getVisitante();
        }
    }

    /**
     * Clase interna auxiliar para representar de forma estructurada cada emparejamiento.
     */
    private static class Partido {
        private Equipo local;
        private Equipo visitante;

        public Partido(Equipo local, Equipo visitante) {
            this.local = local;
            this.visitante = visitante;
        }

        public Equipo getLocal() { return local; }
        public Equipo getVisitante() { return visitante; }
    }
}