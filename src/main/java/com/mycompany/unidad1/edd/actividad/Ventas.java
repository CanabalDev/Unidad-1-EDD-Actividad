package com.mycompany.unidad1.edd.actividad;

/**
 *
 * @author lm-carlos
 */
public class Ventas {

    Producto producto;
    // ventas es una matriz, donde las filas representan los meses, y las 
    // columnas representan los días del mes.
    int[][] ventas;

    public Ventas() {
    }

    public Ventas(Producto producto, int[][] ventas) {
        this.producto = producto;
        this.ventas = ventas;
    }

    public int[][] getVentas() {
        return ventas;
    }

    public void setVentas(int[][] ventas) {
        this.ventas = ventas;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append("\nProducto: ").append(producto.nombre()).append("\n");
        sb.append("====================================\n");

        // Encabezado (días)
        sb.append("Mes/Día\t");
        for (int j = 0; j < ventas[0].length; j++) {
            sb.append("D").append(j + 1).append("\t");
        }
        sb.append("\n");

        // Filas (meses)
        for (int i = 0; i < ventas.length; i++) {
            sb.append("Mes ").append(i + 1).append("\t");

            for (int j = 0; j < ventas[i].length; j++) {
                sb.append(ventas[i][j]).append("\t");
            }
            sb.append("\n");
        }

        return sb.toString();
    }

}
