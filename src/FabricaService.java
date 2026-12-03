import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class FabricaService {
   private Map<String, Ingrediente> inventario;
   private List<Receta> catalogoRecetas;
   public FabricaService() {
      this.inventario = new LinkedHashMap<>();
      this.catalogoRecetas = new ArrayList<>();
      cargarDatosIniciales();
   }
   private void cargarDatosIniciales() {
        // NOTA PARA PARTICIPANTE 4:
        // Declara y captura aquí las variables que ingrese el usuario (por ejemplo:
        // nombreIngrediente, unidadMedida, stockActual, stockMinimo, galletasPorLote, cantidadInsumo)
        // para alimentar los datos cuando el usuario interactúe con el programa.
        // por favor ten presente los nombres de las variables que declare dentro de esta parte para que asi se puedan tomar los datos de manera correcta.
      registrarIngrediente(new Ingrediente(nombreHarina, unidadGramos, harinaInicial, harinaMinima));
      registrarIngrediente(new Ingrediente(nombreAzucar, unidadGramos, azucarInicial, azucarMinima));
      registrarIngrediente(new Ingrediente(nombreMantequilla, unidadGramos, mantequillaInicial, mantequillaMinima));
      registrarIngrediente(new Ingrediente(nombreChispas, unidadGramos, ChispasIniciales, ChispasMinima));
      registrarIngrediente(new Ingrediente(nombreHuevos, unidadUnidades, huevosiniciales, huevosminimo));

      Receta chispas = new Receta(nombreRecetaChispas, loteChispas);
      chispas.agregarInsumo(claveHarina, insumoHarinaChispas);
      chispas.agregarInsumo(claveAzucar, insumoAzucarChispas);
      chispas.agregarInsumo(claveMantequilla, insumoMantequillaChispas);
      chispas.agregarInsumo(claveChispas, insumoChispasChispas);
      chispas.agregarInsumo(claveHuevos, insumoHuevosChispas);
      catalogoRecetas.add(chispas);

      Receta mantequilla = new Receta(nombreRecetaMantequilla, loteMantequilla);
      mantequilla.agregarInsumo(claveHarina, insumoHarinaMantequilla);
      mantequilla.agregarInsumo(claveAzucar, insumoAzucarMantequilla);
      mantequilla.agregarInsumo(claveMantequilla, insumoMantequillaMantequilla);
      mantequilla.agregarInsumo(claveHuevos, insumoHuevosMantequilla);
      catalogoRecetas.add(mantequilla);

      public void registrarIngrediente(Ingrediente ingrediente) {
         if (ingrediente != null) {
            inventario.put(ingrediente.getNombre().trim().toLowerCase(), ingrediente);
         }
      }
      public boolean agregarStockIngrediente(String nombre, double cantidad) {
        if (nombre == null || cantidad <= 0) {
            return false;
        }
        Ingrediente ing = inventario.get(nombre.trim().toLowerCase());
        if (ing == null) {
            return false;
        }
        ing.agregarStock(cantidad);
        return true;
      }
      public int calcularMaximoGalletas(Receta receta) {
        if (receta == null || receta.getGalletasPorLote() <= 0) {
            return 0;
        }

        Double maxLotes = Double.MAX_VALUE;
        Map<String, Double> insumos = receta.getInsumosRequeridos();

        if (insumos == null || insumos.isEmpty()) {
            return 0;
        }

        for (Map.Entry<String, Double> entry : insumos.entrySet()) {
            String clave = entry.getKey().trim().toLowerCase();
            double cantidadPorLote = entry. getValue();
            Ingrediente ing = inventario.get(clave);
            
            if  (ing == null || cantidadPorLote <= 0) {
                return 0;
            }
            double lotesDisponibles = ing.getStockActual() / cantidadPorLote;
                    if (lotesDisponibles < maxLotes) {
                        maxLotes= lotesDisponibles;
                    }  
            }

            if (maxLotes == Double.MAX_VALUE || maxLotes < 0) {
                return 0;
            }

            return (int) Math.floor(maxLotes * receta.getGalletasPorLote());

        }
     public String producirGalletas (Receta receta, int cantidadDeseada) { 
        if ( receta == null) {
            return "Receta inválida.";
        }
        if (cantidadDeseada <= 0) {
            return "La cantidad a producir debe ser mayor que cero.";
        }
        Map<String, Double> necesarios = receta.calcularInsumosPorMeta(cantidadDeseada);
        StringBuilder faltantes = new StringBuilder();

        for (Map.Entry<String, Double> entry : necesarios.entrySet()) {
            String clave = entry.getKey().trim().toLowerCase();
            double requerido = entry.getValue();
            Ingrediente ing = inventario.get(clave);

            if (ing== null) {
                faltantes.append("Falta el ingrediente en inventario: ").append(entry.getKey()); 
            } else if (ing.getStockActual() < requerido) {
                double falta = requerido - ing.getStockActual();
                faltantes.append(String.format(
                    "\n- %s: faltan %.2f %s",
                    ing.getNombre(), falta, ing.getUnidad()
                ));
            }
        }

        if (faltantes.length() > 0) {
            return "No alcanza el inventario para producir" + cantidadDeseada + "galletas" + faltantes;  
        }

        for (Map.Entry<String, Double> entry : necesarios.entrySet()) {
            String clave = entry.getKey().trim().toLowerCase();
            double requerido = entry.getValue();
            Inventario.get(clave).consumirStock(requerido);
        }

        return "Produccion registrada: " + cantidadDeseada + "galletas de " + receta.getNombreGalleta() + ".";
     }

     public String generarListaCompras(Receta receta, int metaGalletas) {
        if (receta == null) {
            return "Receta no válida para generar lista de compras.";
        }
        if (metaGalletas <= 0) {
            return "La meta de galletas debe ser mayor que cero.";
        }

        Map<String, Double> necesarios = receta.calcularInsumosPorMeta(metaGalletas);
        StringBuilder lista = new StringBuilder();
        lista.append("Lista de compras sugeridas para ")
        .append(metaGalletas)
        .append(" galletas de ")
        .append(receta.getNombreGalleta())
        .append(".");

        boolean hayCompras = false;

        for (Map.Entry<String, Double> entry : necesarios.entrySet()) {
            String clave = entry.getKey().trim().toLowerCase();
            double requeridoParaMeta = entry.getValue();
            Ingrediente ing = inventario.get(clave);

            if (ing == null) {
                lista.append(String.format(
                   "\n- %s: comprar %.2f %s (stock actual: %.2f, mínimo: %.2f, requerido meta: %.2f)",
                   entry.getKey(), requeridoParaMeta
                ));
                hayCompras = true;
            } else {
                double objetivoTotal = Math.max(requeridoParaMeta, ing.getStockMinimo());
                if (ing.getStockActual()< objetivoTotal) {
                    double aComprar = objetivoTotal - ing.getStockActual();
                    lista.append(String.format(
                      "\n- %s: comprar %.2f %s (stock actual: %.2f, mínimo: %.2f, requerido meta: %.2f)",
                       ing.getNombre(), aComprar, ing.getUnidad(),
                       ing.getStockActual(), ing.getStockMinimo(),requeridoParaMeta
                    ));
                    hayCompras = true;
                }
            }
        }

        if (!hayCompras){
            lista.append("\nNo es necesario comprar insumos: el inventario cubre la meta y el stock mínimo.");
        }
        return lista.toString();    
   }
   public Map<String,Ingrediente> getInventario() {
    return inventario;
   }
   public List<Receta> getCatalogoRecetas() {
    return catalogoRecetas;
   }
}