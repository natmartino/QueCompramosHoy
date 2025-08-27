package com.quecompramoshoy.app.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "productos")
data class Producto(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    
    val nombre: String,
    val descripcion: String? = null,
    val categoria: String,
    val precioEstimado: Double = 0.0,
    val marca: String? = null,
    val codigoBarras: String? = null,
    val unidadMedida: String = "unidad", // unidad, kg, litros, etc.
    val imagenUrl: String? = null,
    val fechaCreacion: Date = Date(),
    val fechaActualizacion: Date = Date(),
    val activo: Boolean = true
) {
    companion object {
        // Categorías predefinidas
        const val CATEGORIA_FRUTAS_VERDURAS = "Frutas y Verduras"
        const val CATEGORIA_CARNES_PESCADOS = "Carnes y Pescados"
        const val CATEGORIA_LACTEOS = "Lácteos"
        const val CATEGORIA_PANADERIA = "Panadería"
        const val CATEGORIA_BEBIDAS = "Bebidas"
        const val CATEGORIA_LIMPIEZA = "Limpieza"
        const val CATEGORIA_CUIDADO_PERSONAL = "Cuidado Personal"
        const val CATEGORIA_OTROS = "Otros"
        
        val CATEGORIAS_DISPONIBLES = listOf(
            CATEGORIA_FRUTAS_VERDURAS,
            CATEGORIA_CARNES_PESCADOS,
            CATEGORIA_LACTEOS,
            CATEGORIA_PANADERIA,
            CATEGORIA_BEBIDAS,
            CATEGORIA_LIMPIEZA,
            CATEGORIA_CUIDADO_PERSONAL,
            CATEGORIA_OTROS
        )
    }
    
    fun getPrecioFormateado(): String {
        return if (precioEstimado > 0) {
            "€%.2f".format(precioEstimado)
        } else {
            "Precio no disponible"
        }
    }
}
