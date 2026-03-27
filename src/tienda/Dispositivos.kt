package tienda

class Laptop(
    override val nombre: String,
    override val precio: Double,
    val marca: String
) : Producto(), Vendible {

    constructor(marca: String) : this(
        nombre = "Laptop Genérica",
        precio = 999.99,
        marca = marca
    )

    override fun mostrarInfo() {
        println("Producto: $nombre | Marca: $marca | Precio: $$precio")
    }

    override fun vender() {
        println("Vendiendo laptop $marca...")
    }
}

class Telefono(
    override val nombre: String,
    override val precio: Double,
    val modelo: String
) : Producto(), Vendible {

    override fun mostrarInfo() {
        println("Producto: $nombre | Modelo: $modelo | Precio: $$precio")
    }

    override fun vender() {
        println("Vendiendo teléfono $modelo...")
    }
}