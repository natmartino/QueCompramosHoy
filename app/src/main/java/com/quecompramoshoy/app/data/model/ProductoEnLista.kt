package com.quecompramoshoy.app.data.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import java.util.Date

@Entity(
    tableName = "productos_en_lista",
    foreignKeys = [
        ForeignKey(
            entity = ListaCompras::class,
            parentColumns = ["id"],
            childColumns = ["listaId"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = Producto::class,
            parentColumns = ["id"],
            childColumns = ["productoId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class ProductoEnLista(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    
    val listaId: Long,
    val productoId: Long,
    val cantidad: Double = 1.0,
    val unidadMedida: String = "unidad",
    val precioUnitario: Double = 0.0,
    val precioTotal: Double = 0.0,
    val comprado: Boolean = false,
    val notas: String? = null,
    val fechaAñadido: Date = Date(),
    val fechaComprado: Date? = null,
    val tiendaComprado: String? = null,
    val prioridad: Int = 0 // 0=normal, 1=alta, -1=baja
) {
    fun getPrecioTotalCalculado(): Double {
        return cantidad * precioUnitario
    }
    
    fun getPrecioTotalFormateado(): String {
        val total = if (precioTotal > 0) precioTotal else getPrecioTotalCalculado()
        return "€%.2f".format(total)
    }
    
    fun getCantidadFormateada(): String {
        return if (cantidad == cantidad.toInt().toDouble()) {
            "${cantidad.toInt()} $unidadMedida"
        } else {
            "$cantidad $unidadMedida"
        }
    }
    
    fun getPrioridadTexto(): String {
        return when (prioridad) {
            1 -> "Alta"
            -1 -> "Baja"
            else -> "Normal"
        }
    }
}
