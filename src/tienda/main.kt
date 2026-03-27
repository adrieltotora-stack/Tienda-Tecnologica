package tienda

fun main() {
    println("=== Tienda de Tecnología ===\n")

    val laptop1 = Laptop("Laptop Lenovo", 1200.00, "Lenovo")
    val laptop2 = Laptop("HP")
    val telefono = Telefono("iPhone 15", 1500.00, "Apple")

    val productos = listOf(laptop1, laptop2, telefono)

    productos.forEach { producto ->
        producto.mostrarInfo()
        if (producto is Vendible) {
            producto.vender()
        }
        println()
    }
}