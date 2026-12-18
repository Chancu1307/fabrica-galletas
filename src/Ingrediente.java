
// Punto 1: Clase Ingrediente
// Autor: Julio Cesar Rueda

public class Ingrediente {

    // Atributos privados (encapsulamiento)
    private String nombre;
    private String unidad;
    private double stockActual;
    private double stockMinimo;

    // Constructor
    public Ingrediente(String nombre, String unidad,
                       double stockActual, double stockMinimo) {

        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "El nombre del ingrediente no puede estar vacío.");
        }

        if (unidad == null || unidad.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "La unidad de medida no puede estar vacía.");
        }

        if (!Double.isFinite(stockActual) || stockActual < 0) {
            throw new IllegalArgumentException(
                "El stock actual debe ser finito y no negativo.");
        }

        if (!Double.isFinite(stockMinimo) || stockMinimo < 0) {
            throw new IllegalArgumentException(
                "El stock mínimo debe ser finito y no negativo.");
        }

        this.nombre = nombre.trim();
        this.unidad = unidad.trim();
        this.stockActual = stockActual;
        this.stockMinimo = stockMinimo;
    }

    // Getters: consulta de los atributos

    public String getNombre() {
        return nombre;
    }

    public String getUnidad() {
        return unidad;
    }

    public double getStockActual() {
        return stockActual;
    }

    public double getStockMinimo() {
        return stockMinimo;
    }

    // Setters: modificación controlada de los atributos

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "El nombre del ingrediente no puede estar vacío.");
        }
        this.nombre = nombre.trim();
    }

    public void setUnidad(String unidad) {
        if (unidad == null || unidad.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "La unidad de medida no puede estar vacía.");
        }
        this.unidad = unidad.trim();
    }

    public void setStockActual(double stockActual) {
        if (!Double.isFinite(stockActual) || stockActual < 0) {
            throw new IllegalArgumentException(
                "El stock actual debe ser finito y no negativo.");
        }
        this.stockActual = stockActual;
    }

    public void setStockMinimo(double stockMinimo) {
        if (!Double.isFinite(stockMinimo) || stockMinimo < 0) {
            throw new IllegalArgumentException(
                "El stock mínimo debe ser finito y no negativo.");
        }
        this.stockMinimo = stockMinimo;
    }

    // Métodos de gestión del inventario

    public void agregarStock(double cantidad) {

        if (!Double.isFinite(cantidad) || cantidad <= 0) {
            throw new IllegalArgumentException(
                "La cantidad a agregar debe ser finita y mayor que cero.");
        }

        setStockActual(stockActual + cantidad);
    }

    public void consumirStock(double cantidad) {

        if (!Double.isFinite(cantidad) || cantidad <= 0) {
            throw new IllegalArgumentException(
                "La cantidad a consumir debe ser finita y mayor que cero.");
        }

        if (cantidad > stockActual) {
            throw new IllegalArgumentException(
                "Stock insuficiente para el ingrediente: " + nombre);
        }

        setStockActual(stockActual - cantidad);
    }


}
