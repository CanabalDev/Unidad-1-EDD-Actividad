package com.mycompany.unidad1.edd.actividad;

/**
 *
 * @author lm-carlos
 */
public record Producto(String nombre, int precio) {

    @Override
    public String toString() {
        return "\nProducto{" + "nombre=" + nombre + ", precio=" + precio + "}";
    }

}
