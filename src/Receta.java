import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* Cada receta define cuantas galletas salen por lote y que cantidad de cada insumo se necesita para producir 1 lote. 
Los nombres de los insumos se guardan en minusculas para que coincidan con las claves del inventario.

*NOTA*
El documento no nombra el metodo de calculo proporcional. 
Para los compañeros que eliguieron el paso 3 y 4 el metodo se llama calcularInsumosPorMeta(int metaGalletas) y devuelve un Map<String, Double>.

*/

public class Receta {

    // Atributos privados (encapsulamiento)
    private String nombreGalleta;
    private int galletasPorLote;
    private Map<String, Double> insumosRequeridos; // nombre en minusculas, cantidad por lote

    // Constructor
    public Receta(String nombreGalleta, int galletasPorLote) {
        if (nombreGalleta == null || nombreGalleta.trim().isEmpty()) {
            throw new IllegalArgumentException("Debe ingresar el nombre de la galleta");
        }
        if (galletasPorLote <= 0) {
            throw new IllegalArgumentException("Las galletas por lote deben ser mayores a cero.");
        }
        this.nombreGalleta = nombreGalleta.trim();
        this.galletasPorLote = galletasPorLote;
        this.insumosRequeridos = new LinkedHashMap<>(); // mantiene el orden de insercion
    }

    /* Agrega (o actualiza) un insumo.
    @param nombreIngrediente nombre del ingrediente (se guarda en minusculas)
    @param cantidadPorLote   cantidad necesaria para un lote completo (debe ser mayor a 0)
     */
    public void agregarInsumo(String nombreIngrediente, double cantidadPorLote) {
        if (nombreIngrediente == null || nombreIngrediente.trim().isEmpty()) {
            throw new IllegalArgumentException("Debe ingresar el nombre del ingrediente.");
        }
        if (cantidadPorLote <= 0) {
            throw new IllegalArgumentException("La cantidad por lote debe ser mayor a cero.");
        }
        insumosRequeridos.put(nombreIngrediente.trim().toLowerCase(), cantidadPorLote);
    }

    // Getters
    public String getNombreGalleta() {
        return nombreGalleta;
    }

    public int getGalletasPorLote() {
        return galletasPorLote;
    }

    // Devuelve los insumos por lote en modo solo lectura, para que otras clases no puedan modificar la formula sin pasar por agregarInsumo().
     
    public Map<String, Double> getInsumosRequeridos() {
        return Collections.unmodifiableMap(insumosRequeridos);
    }

    /* Calcula de forma proporcional la cantidad de cada insumo necesaria para fabricar una meta de galletas.
     @param metaGalletas cantidad de galletas que se quiere producir (debe ser mayor o igual a 0)
     @return mapa: nombre del ingrediente mencionando + la cantidad total requerida
     */
    public Map<String, Double> calcularInsumosPorMeta(int metaGalletas) {
        if (metaGalletas < 0) {
            throw new IllegalArgumentException("La meta de galletas no puede ser negativa.");
        }
        Map<String, Double> resultado = new LinkedHashMap<>();
        for (Map.Entry<String, Double> insumo : insumosRequeridos.entrySet()) {
            double cantidadTotal = insumo.getValue() * metaGalletas / galletasPorLote;
            resultado.put(insumo.getKey(), cantidadTotal);
        }
        return resultado;
    }

    // Calcula cuantos lotes completos hacen falta para alcanzar la meta (siempre se redondea hacia arriba).

    public int calcularLotesNecesarios(int metaGalletas) {
        if (metaGalletas < 0) {
            throw new IllegalArgumentException("La meta de galletas no puede ser negativa.");
        }
        return (int) Math.ceil((double) metaGalletas / galletasPorLote);
    }

    // Presentacion
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Receta: ").append(nombreGalleta)
          .append(" (").append(galletasPorLote).append(" galletas por lote)\n");
        for (Map.Entry<String, Double> insumo : insumosRequeridos.entrySet()) {
            sb.append("  - ").append(insumo.getKey())
              .append(": ").append(insumo.getValue()).append("\n");
        }
        return sb.toString();
    }
}
