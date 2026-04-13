package com.mycompany.unidad1.edd.actividad;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author lm-carlos
 */
public class Actividad1 {

    public static void ejercicio() {

        Scanner keyboard = new Scanner(System.in);

        List<Producto> listadoProductos = new ArrayList<>();
        List<Ventas> listadoVentas = new ArrayList<>();

        int opcion;

        do {
            System.out.println("\n===== MENÚ =====");
            System.out.println("1. Crear Productos");
            System.out.println("2. Registrar Ventas");
            System.out.println("3. Ver Reporte");
            System.out.println("4. Ver Reporte por Producto");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion = keyboard.nextInt();
            keyboard.nextLine();

            switch (opcion) {
                case 1:
                    crearProductos(keyboard, listadoProductos);
                    break;
                case 2:
                    registrarVentas(keyboard, listadoProductos, listadoVentas);
                    break;
                case 3:
                    mostrarReporte(listadoProductos, listadoVentas);
                    break;
                case 4:
                    reportePorProducto(keyboard, listadoProductos, listadoVentas);
                    break;
            }

        } while (opcion != 0);
    }

    public static void crearProductos(Scanner keyboard, List<Producto> listadoProductos) {

        while (true) {
            System.out.print("Nombre: ");
            String nombre = keyboard.nextLine();

            System.out.print("Precio: ");
            int precio = keyboard.nextInt();
            keyboard.nextLine();

            listadoProductos.add(new Producto(nombre, precio));

            System.out.print("¿Agregar otro? (s/n): ");
            String r = keyboard.nextLine();

            if (r.equalsIgnoreCase("n")) {
                break;
            }
        }
    }

    public static void registrarVentas(Scanner keyboard, List<Producto> productos, List<Ventas> listaDeVentas) {

        if (productos.isEmpty()) {
            System.out.println("No hay productos.");
            return;
        }

        while (true) {

            for (int i = 0; i < productos.size(); i++) {
                System.out.println((i + 1) + ". " + productos.get(i).nombre());
            }

            System.out.print("Seleccione producto: ");
            int index = keyboard.nextInt() - 1;
            keyboard.nextLine();

            if (index < 0 || index >= productos.size()) {
                System.out.println("Producto inválido.");
                continue;
            }

            Producto seleccionado = productos.get(index);

            Ventas ventaExistente = null;

            for (Ventas v : listaDeVentas) {
                if (v.producto.equals(seleccionado)) {
                    ventaExistente = v;
                    break;
                }
            }

            int[][] matriz;

            if (ventaExistente != null) {
                matriz = ventaExistente.getVentas();
            } else {
                matriz = new int[4][10]; // 4 meses, 10 días
            }

            System.out.print("Ingrese mes (1-4): ");
            int mes = keyboard.nextInt() - 1;

            System.out.print("Ingrese día (1-10): ");
            int dia = keyboard.nextInt() - 1;

            System.out.print("Cantidad vendida: ");
            int cantidad = keyboard.nextInt();
            keyboard.nextLine();

            // Validacion
            if (mes < 0 || mes >= 4 || dia < 0 || dia >= 10) {
                System.out.println("Fecha inválida.");
                continue;
            }

            matriz[mes][dia] += cantidad;

            if (ventaExistente != null) {
                ventaExistente.setVentas(matriz);
            } else {
                listaDeVentas.add(new Ventas(seleccionado, matriz));
            }

            System.out.println("Venta registrada correctamente.");

            System.out.print("¿Registrar otra venta? (s/n): ");
            String r = keyboard.nextLine();

            if (r.equalsIgnoreCase("n")) {
                break;
            }
        }
    }

    public static void mostrarReporte(List<Producto> productos, List<Ventas> ventasList) {

        int totalGeneral = 0;

        for (Ventas v : ventasList) {

            int total = 0;
            int[][] matriz = v.getVentas();

            for (int i = 0; i < matriz.length; i++) {
                for (int j = 0; j < matriz[i].length; j++) {
                    total += matriz[i][j];
                }
            }

            int totalDinero = total * v.producto.precio();

            System.out.println("Producto: " + v.producto.nombre()
                    + " | Total ventas: " + totalDinero);

            totalGeneral += totalDinero;
        }

        System.out.println("TOTAL GENERAL: " + totalGeneral);

        Ventas masVendido = null;
        int max = -1;

        for (Ventas v : ventasList) {
            int total = 0;

            for (int[] fila : v.getVentas()) {
                for (int val : fila) {
                    total += val;
                }
            }

            if (total > max) {
                max = total;
                masVendido = v;
            }
        }

        if (masVendido != null) {
            System.out.println("Más vendido: " + masVendido.producto.nombre()
                    + " (" + max + " unidades)");
        }
    }

    public static void reportePorProducto(Scanner keyboard,
            List<Producto> productos,
            List<Ventas> ventasList) {

        if (productos.isEmpty()) {
            System.out.println("No hay productos registrados.");
            return;
        }

        for (int i = 0; i < productos.size(); i++) {
            System.out.println((i + 1) + ". " + productos.get(i).nombre());
        }

        System.out.print("Seleccione producto: ");
        int index = keyboard.nextInt() - 1;
        keyboard.nextLine();

        if (index < 0 || index >= productos.size()) {
            System.out.println("Opción inválida.");
            return;
        }

        Producto seleccionado = productos.get(index);

        Ventas venta = null;

        for (Ventas v : ventasList) {
            if (v.producto.equals(seleccionado)) {
                venta = v;
                break;
            }
        }

        if (venta == null) {
            System.out.println("Este producto no tiene ventas registradas.");
        } else {
            System.out.println(venta);
        }
    }
}
