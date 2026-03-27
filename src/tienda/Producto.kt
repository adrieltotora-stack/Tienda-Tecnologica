package tienda

abstract class Producto {
    abstract val nombre: String
    abstract val precio: Double
    abstract fun mostrarInfo()
}

interface Vendible {
    fun vender()
}