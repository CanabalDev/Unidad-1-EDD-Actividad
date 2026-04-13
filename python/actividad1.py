# main.py

from modelos import Producto, Ventas


def crear_productos(productos):
    while True:
        nombre = input("Nombre: ")
        precio = int(input("Precio: "))

        productos.append(Producto(nombre, precio))

        r = input("¿Agregar otro? (s/n): ")
        if r.lower() == "n":
            break


def registrar_ventas(productos, lista_ventas):
    if not productos:
        print("No hay productos.")
        return

    while True:
        for i, p in enumerate(productos):
            print(f"{i+1}. {p.nombre}")

        index = int(input("Seleccione producto: ")) - 1

        if index < 0 or index >= len(productos):
            print("Producto inválido.")
            continue

        seleccionado = productos[index]

        venta_existente = None
        for v in lista_ventas:
            if v.producto == seleccionado:
                venta_existente = v
                break

        if venta_existente:
            matriz = venta_existente.get_ventas()
        else:
            matriz = [[0 for _ in range(10)] for _ in range(4)]

        mes = int(input("Ingrese mes (1-4): ")) - 1
        dia = int(input("Ingrese día (1-10): ")) - 1
        cantidad = int(input("Cantidad vendida: "))

        if mes < 0 or mes >= 4 or dia < 0 or dia >= 10:
            print("Fecha inválida.")
            continue

        matriz[mes][dia] += cantidad

        if venta_existente:
            venta_existente.set_ventas(matriz)
        else:
            lista_ventas.append(Ventas(seleccionado, matriz))

        print("Venta registrada correctamente.")

        r = input("¿Registrar otra venta? (s/n): ")
        if r.lower() == "n":
            break


def mostrar_reporte(ventas_list):
    total_general = 0

    for v in ventas_list:
        total = sum(sum(fila) for fila in v.get_ventas())
        total_dinero = total * v.producto.precio

        print(f"Producto: {v.producto.nombre} | Total ventas: {total_dinero}")

        total_general += total_dinero

    print("TOTAL GENERAL:", total_general)

    mas_vendido = None
    max_ventas = -1

    for v in ventas_list:
        total = sum(sum(fila) for fila in v.get_ventas())

        if total > max_ventas:
            max_ventas = total
            mas_vendido = v

    if mas_vendido:
        print(f"Más vendido: {mas_vendido.producto.nombre} ({max_ventas} unidades)")


def reporte_por_producto(productos, ventas_list):
    if not productos:
        print("No hay productos.")
        return

    for i, p in enumerate(productos):
        print(f"{i+1}. {p.nombre}")

    index = int(input("Seleccione producto: ")) - 1

    if index < 0 or index >= len(productos):
        print("Opción inválida.")
        return

    seleccionado = productos[index]

    venta = None
    for v in ventas_list:
        if v.producto == seleccionado:
            venta = v
            break

    if venta:
        print(venta)
    else:
        print("Este producto no tiene ventas registradas.")


def main():
    productos = []
    ventas = []

    while True:
        print("\n===== MENÚ =====")
        print("1. Crear Productos")
        print("2. Registrar Ventas")
        print("3. Ver Reporte")
        print("4. Ver Reporte por Producto")
        print("0. Salir")

        opcion = input("Opción: ")

        if opcion == "1":
            crear_productos(productos)
        elif opcion == "2":
            registrar_ventas(productos, ventas)
        elif opcion == "3":
            mostrar_reporte(ventas)
        elif opcion == "4":
            reporte_por_producto(productos, ventas)
        elif opcion == "0":
            break


if __name__ == "__main__":
    main()