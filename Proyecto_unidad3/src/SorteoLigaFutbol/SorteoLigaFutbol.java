package SorteoLigaFutbol;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class SorteoLigaFutbol {
    
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE SORTEO - LIGA DE FÚTBOL UNIVERSIDAD POLITECNICA SALESIANA===");
        System.out.println("Liga formada por 16 equipos de las diferentes carreras de la univeridad");
        
        try {
            ejecutarSorteo();
        } catch (Exception e) {
            System.out.println("Error en el sistema: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
    
    public static void ejecutarSorteo() {
        String etapa = seleccionarEtapa();
        List<String> equipos = ingresarEquipos(etapa);
        
        System.out.println("\n=== REALIZANDO SORTEO PARA " + etapa.toUpperCase() + " ===");
        System.out.println("Equipos participantes: " + equipos);
        
        List<Partido> partidos = realizarSorteoRecursivo(equipos, new ArrayList<>());
        
        mostrarResultados(etapa, partidos);
    }
    

    public static String seleccionarEtapa() {
        System.out.println("\n--- Selección de Etapa ---");
        System.out.println("1. Octavos de final");
        System.out.println("2. Cuartos de final");
        System.out.println("3. Semifinales");
        
        int opcion;
        while (true) {
            try {
                System.out.print("Seleccione la etapa (1-3): ");
                opcion = Integer.parseInt(scanner.nextLine());
                
                if (opcion >= 1 && opcion <= 3) {
                    break;
                } else {
                    System.out.println("Error: Debe seleccionar una opción entre 1 y 3");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Debe ingresar un número válido");
            }
        }
        
        switch (opcion) {
            case 1: return "octavos de final";
            case 2: return "cuartos de final";
            case 3: return "semifinales";
            default: return "octavos de final";
        }
    }
    

    public static List<String> ingresarEquipos(String etapa) {
        int cantidadEquipos = obtenerCantidadEquipos(etapa);
        List<String> equipos = new ArrayList<>();
        
        System.out.println("\n--- Ingreso de Equipos para " + etapa + " ---");
        System.out.println("Debe ingresar " + cantidadEquipos + " equipos");
        
        for (int i = 0; i < cantidadEquipos; i++) {
            while (true) {
                try {
                    System.out.print("Equipo " + (i + 1) + ": ");
                    String equipo = scanner.nextLine().trim();
                    
                    if (equipo.isEmpty()) {
                        System.out.println("Error: El nombre del equipo no puede estar vacío");
                        continue;
                    }
                    
                    if (equipos.contains(equipo)) {
                        System.out.println("Error: El equipo '" + equipo + "' ya fue ingresado");
                        continue;
                    }
                    
                    equipos.add(equipo);
                    break;
                    
                } catch (Exception e) {
                    System.out.println("Error al ingresar el equipo: " + e.getMessage());
                }
            }
        }
        
        return equipos;
    }
    

    private static int obtenerCantidadEquipos(String etapa) {
        switch (etapa) {
            case "octavos de final": return 16;
            case "cuartos de final": return 8;
            case "semifinales": return 4;
            default: return 16;
        }
    }
    

    public static List<Partido> realizarSorteoRecursivo(List<String> equipos, List<Partido> partidos) {
        if (equipos.isEmpty()) {
            return partidos;
        }
        
        if (equipos.size() == 1) {
            System.out.println("Atención: El equipo '" + equipos.get(0) + "' avanza directamente");
            return partidos;
        }
        
        Random random = new Random();
        int index1 = random.nextInt(equipos.size());
        String equipo1 = equipos.get(index1);
        equipos.remove(index1);
        
        int index2 = random.nextInt(equipos.size());
        String equipo2 = equipos.get(index2);
        equipos.remove(index2);
        

        Partido partido = new Partido(equipo1, equipo2);
        partidos.add(partido);
        
        System.out.println("Emparejamiento: " + equipo1 + " vs " + equipo2);
        

        return realizarSorteoRecursivo(equipos, partidos);
    }
    

    public static void mostrarResultados(String etapa, List<Partido> partidos) {
        System.out.println("\n=== RESULTADOS DEL SORTEO - " + etapa.toUpperCase() + " ===");
        System.out.println("=========================================");
        
        for (int i = 0; i < partidos.size(); i++) {
            Partido partido = partidos.get(i);
            System.out.printf("Partido %d: %-20s vs %-20s%n", 
                (i + 1), partido.getEquipoLocal(), partido.getEquipoVisitante());
        }
        
        System.out.println("=========================================");
        System.out.println("Total de partidos: " + partidos.size());
        
        if (etapa.equals("semifinales")) {
            System.out.println("\n--- Finalistas ---");
            System.out.println("Los ganadores de estos partidos avanzan a la FINAL");
        }
    }
}
