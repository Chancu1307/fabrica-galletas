
import java.util.Scanner;

public class Main {

    // Unidades y claves normalizadas
    public static final String UNIDAD_GRAMOS = "g";
    public static final String UNIDAD_UNIDADES = "unidades";

    public static final String CLAVE_HARINA = "harina";
    public static final String CLAVE_AZUCAR = "azucar";
    public static final String CLAVE_MANTEQUILLA = "mantequilla";
    public static final String CLAVE_CHISPAS = "chispas de chocolate";
    public static final String CLAVE_HUEVOS = "huevos";

    // Nombres de ingredientes
    public static final String NOMBRE_HARINA = "Harina";
    public static final String NOMBRE_AZUCAR = "Azucar";
    public static final String NOMBRE_MANTEQUILLA = "Mantequilla";
    public static final String NOMBRE_CHISPAS = "Chispas de chocolate";
    public static final String NOMBRE_HUEVOS = "Huevos";

    // Stock inicial y mínimo
    public static final double STOCK_HARINA = 2000.0;
    public static final double MIN_HARINA = 500.0;

    public static final double STOCK_AZUCAR = 1000.0;
    public static final double MIN_AZUCAR = 250.0;

    public static final double STOCK_MANTEQUILLA = 1000.0;
    public static final double MIN_MANTEQUILLA = 250.0;

    public static final double STOCK_CHISPAS = 600.0;
    public static final double MIN_CHISPAS = 150.0;

    public static final double STOCK_HUEVOS = 24.0;
    public static final double MIN_HUEVOS = 6.0;

    // Recetas y lotes
    public static final String NOMBRE_RECETA_CHISPAS = "Galletas Chispas";
    public static final int LOTE_CHISPAS = 12;

    public static final String NOMBRE_RECETA_MANTEQUILLA = "Galletas Mantequilla";
    public static final int LOTE_MANTEQUILLA = 12;

    // Insumos por lote - Receta Chispas
    public static final double INSUMO_HARINA_CHISPAS = 250.0;
    public static final double INSUMO_AZUCAR_CHISPAS = 120.0;
    public static final double INSUMO_MANTEQUILLA_CHISPAS = 120.0;
    public static final double INSUMO_CHISPAS_CHISPAS = 100.0;
    public static final double INSUMO_HUEVOS_CHISPAS = 2.0;

    // Insumos por lote - Receta Mantequilla
    public static final double INSUMO_HARINA_MANTEQUILLA = 220.0;
    public static final double INSUMO_AZUCAR_MANTEQUILLA = 100.0;
    public static final double INSUMO_MANTEQUILLA_MANTEQUILLA = 150.0;
    public static final double INSUMO_HUEVOS_MANTEQUILLA = 1.0;

    public static void main(String[] args) {
        FabricaService servicio = new FabricaService();
        Scanner scanner = new Scanner(System.in);
        int opcion = -1;

        while (opcion != 0) {
            System.out.println("\n=== FABRICA DE GALLETAS ===");
            System.out.println("1. Ver inventario");
            System.out.println("2. Ver catalogo de recetas");
            System.out.println("3. Agregar stock a ingrediente");
            System.out.println("4. Calcular maximo de galletas por receta");
            System.out.println("5. Producir galletas");
            System.out.println("6. Generar lista de compras");
            System.out.println("0. Salir");
            System.out.print("Elige una opcion: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Ingresa un numero valido.");
                scanner.next();
                continue;
            }
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1 -> mostrarInventario(servicio);
                case 2 -> mostrarRecetas(servicio);
                case 3 -> reponerStock(servicio, scanner);
                case 4 -> calcularMaximo(servicio, scanner);
                case 5 -> producir(servicio, scanner);
                case 6 -> listaCompras(servicio, scanner);
                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("Opcion no valida.");
            }
        }
        scanner.close();
    }

    private static void mostrarInventario(FabricaService servicio) {
        System.out.println("\n--- INVENTARIO ---");
        for (Ingrediente ing : servicio.getInventario().values()) {
            System.out.printf("- %s: %.2f %s (min: %.2f)%n",
                    ing.getNombre(), ing.getStockActual(), ing.getUnidad(), ing.getStockMinimo());
        }
    }

    private static void mostrarRecetas(FabricaService servicio) {
        System.out.println("\n--- RECETAS ---");
        for (int i = 0; i < servicio.getCatalogoRecetas().size(); i++) {
            Receta r = servicio.getCatalogoRecetas().get(i);
            System.out.println((i + 1) + ". " + r.getNombreGalleta() + " (" + r.getGalletasPorLote() + " por lote)");
        }
    }

    private static void reponerStock(FabricaService servicio, Scanner scanner) {
        System.out.print("Nombre del ingrediente: ");
        String nombre = scanner.nextLine();
        System.out.print("Cantidad a agregar: ");
        double cantidad = scanner.nextDouble();
        scanner.nextLine();
        boolean ok = servicio.agregarStockIngrediente(nombre, cantidad);
        System.out.println(ok ? "Stock actualizado." : "No se pudo actualizar el stock.");
    }

    private static void elegirRecetaYEjecutar(FabricaService servicio, Scanner scanner, int modo) {
        mostrarRecetas(servicio);
        if (servicio.getCatalogoRecetas().isEmpty()) {
            return;
        }
        System.out.print("Numero de receta: ");
        int idx = scanner.nextInt() - 1;
        scanner.nextLine();
        if (idx < 0 || idx >= servicio.getCatalogoRecetas().size()) {
            System.out.println("Receta invalida.");
            return;
        }
        Receta receta = servicio.getCatalogoRecetas().get(idx);

        if (modo == 4) {
            int max = servicio.calcularMaximoGalletas(receta);
            System.out.println("Maximo posible: " + max + " galletas.");
        } else if (modo == 5) {
            System.out.print("Cantidad a producir: ");
            int meta = scanner.nextInt();
            scanner.nextLine();
            System.out.println(servicio.producirGalletas(receta, meta));
        } else if (modo == 6) {
            System.out.print("Meta de galletas: ");
            int meta = scanner.nextInt();
            scanner.nextLine();
            System.out.println(servicio.generarListaCompras(receta, meta));
        }
    }

    private static void calcularMaximo(FabricaService servicio, Scanner scanner) {
        elegirRecetaYEjecutar(servicio, scanner, 4);
    }

    private static void producir(FabricaService servicio, Scanner scanner) {
        elegirRecetaYEjecutar(servicio, scanner, 5);
    }

    private static void listaCompras(FabricaService servicio, Scanner scanner) {
        elegirRecetaYEjecutar(servicio, scanner, 6);
    }
}
