package com.example.inventariofuncional4


data class Producto(
    val nombre: String,
    val precio: Double,
    val categoria: String
)
//Extension Function
fun String.nombreValido(): Boolean= this.isNotBlank()

fun Double.precioSuperaUmbral(): Boolean = this >= 30.0

fun Producto.esPremium():Boolean = this.categoria=="Premium"

//Extension Property
val Producto.valorCalculado: String
    get()= if(this.precio.precioSuperaUmbral()) "Caro" else "Economico"


//funcion orden superior
fun procesarProductos(productos: List<Producto>, operacion: (Producto)->Unit){
    for (i in productos) {
        operacion(i)
    }
}

//inline function
inline fun filtrarProductos(productos: List<Producto>,criterio: (Producto)->Boolean) : List<Producto>{
    return productos.filter(criterio)
}

fun ejecutarInventario(){
    val lista= listOf(
        Producto("Cafe",10.5,"Alacena"),
        Producto("Leche",50.3,"Lácteos"),
        Producto("Agua",5.1,"Liquidos"),
        Producto("Fréjol", 34.0,"Granos"),
        Producto("Huevos",25.0,"Proteína"),
        Producto("Salmon",95.0,"Premium"),
        Producto("Vino",150.2,"Premium")
    )

    println("=== Todos los Productos ===")

    procesarProductos(lista)
    {println("Nombre: ${it.nombre}  -  Precio ${it.precio}  -  Categoria ${it.categoria}  -  " +
            "Estado ${it.valorCalculado}")}

    println("=== Productos Caros ===")
    val caros= filtrarProductos(lista){it.precio.precioSuperaUmbral()}

    caros.forEach{
        println("${it.nombre} - ${it.precio}")
    }
    x

}