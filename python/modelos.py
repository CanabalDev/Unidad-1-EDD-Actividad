from dataclasses import dataclass

@dataclass(frozen=True)
class Producto:
    nombre: str
    precio: int


class Ventas:
    def __init__(self, producto, ventas=None):
        self.producto = producto
        # Si no viene matriz, crear 4x10
        self.ventas = ventas if ventas else [[0 for _ in range(10)] for _ in range(4)]

    def get_ventas(self):
        return self.ventas

    def set_ventas(self, ventas):
        self.ventas = ventas

    def __str__(self):
        sb = []

        sb.append(f"\nProducto: {self.producto.nombre}")
        sb.append("====================================")

        # Encabezado
        header = "Mes/Día\t" + "\t".join([f"D{j+1}" for j in range(len(self.ventas[0]))])
        sb.append(header)

        # Filas
        for i in range(len(self.ventas)):
            fila = f"Mes {i+1}\t" + "\t".join(str(x) for x in self.ventas[i])
            sb.append(fila)

        return "\n".join(sb)