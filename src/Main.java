import java.util.Scanner;

/**
 * Clase principal del programa que muestra el menu interactivo
 * para administrar el indice del libro de texto.
 */
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArbolIndice arbol = new ArbolIndice();
        int opcion = 0;

        do {
            System.out.println("\n===== INDICE DE LIBRO (ARBOL BINARIO) =====");
            System.out.println("1. Cargar indice de ejemplo (Unidad II. Geometria)");
            System.out.println("2. Registrar unidad principal (raiz)");
            System.out.println("3. Agregar tema o subtema");
            System.out.println("4. Generar lista de temas (priorizando por niveles)");
            System.out.println("5. Mostrar indice jerarquico (preorden)");
            System.out.println("6. Calcular cantidad de subtemas del libro");
            System.out.println("7. Salir");
            opcion = leerEntero(scanner, "Seleccione una opcion: ");

            switch (opcion) {
                case 1:
                    arbol.cargarEjemplo();
                    System.out.println("Exito: Indice de ejemplo cargado correctamente.");
                    break;

                case 2:
                    System.out.print("Nombre de la unidad: ");
                    String nombreUnidad = scanner.nextLine();
                    int paginaUnidad = leerEntero(scanner, "Numero de pagina: ");
                    if (arbol.insertarRaiz(new ElementoIndice(nombreUnidad, "Unidad", paginaUnidad))) {
                        System.out.println("Exito: Unidad registrada como raiz.");
                    }
                    break;

                case 3:
                    System.out.print("Nombre del elemento padre (Unidad o Tema): ");
                    String padre = scanner.nextLine();
                    System.out.print("Tipo (Tema / Subtema): ");
                    String tipo = scanner.nextLine().trim();
                    if (!tipo.equalsIgnoreCase("Tema") && !tipo.equalsIgnoreCase("Subtema")) {
                        System.out.println("Error: Tipo invalido. Debe escribir 'Tema' o 'Subtema'.");
                        break;
                    }
                    System.out.print("Nombre del " + tipo + ": ");
                    String nombre = scanner.nextLine();
                    int pagina = leerEntero(scanner, "Numero de pagina: ");

                    // Normaliza la capitalizacion del tipo para mantener consistencia al contar subtemas
                    String tipoNormalizado = tipo.equalsIgnoreCase("Tema") ? "Tema" : "Subtema";
                    if (arbol.agregarHijo(padre, new ElementoIndice(nombre, tipoNormalizado, pagina))) {
                        System.out.println("Exito: Elemento agregado al arbol.");
                    }
                    break;

                case 4:
                    arbol.generarListaTemasPorNiveles();
                    break;

                case 5:
                    arbol.mostrarIndiceJerarquico();
                    break;

                case 6:
                    if (arbol.estaVacio()) {
                        System.out.println("Error: El indice del libro esta vacio.");
                    } else {
                        int total = arbol.calcularCantidadSubtemas();
                        System.out.println("Cantidad total de subtemas en el libro: " + total);
                    }
                    break;

                case 7:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Error: Opcion no valida. Intente de nuevo.");
                    break;
            }
        } while (opcion != 7);

        scanner.close();
    }

    // Evita que el programa termine con error si el usuario escribe texto en lugar de un numero
    private static int leerEntero(Scanner scanner, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = scanner.nextLine();
            try {
                return Integer.parseInt(entrada.trim());
            } catch (NumberFormatException e) {
                System.out.println("Error: Debe ingresar un numero entero valido.");
            }
        }
    }
}
