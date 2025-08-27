package com.quecompramoshoy.app.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "listas_compras")
data class ListaCompras(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    
    val nombre: String,
    val descripcion: String? = null,
    val fechaCreacion: Date = Date(),
    val fechaActualizacion: Date = Date(),
    val fechaCompra: Date? = null,
    val completada: Boolean = false,
    val tiendaObjetivo: String? = null,
    val presupuestoEstimado: Double = 0.0,
    val gastoReal: Double = 0.0,
    val activa: Boolean = true
) {
    fun getPresupuestoFormateado(): String {
        return if (presupuestoEstimado > 0) {
            "€%.2f".format(presupuestoEstimado)
        } else {
            "Sin presupuesto"
        }
    }
    
    fun getGastoRealFormateado(): String {
        return if (gastoReal > 0) {
            "€%.2f".format(gastoReal)
        } else {
            "€0.00"
        }
    }
    
    fun getEstadoTexto(): String {
        return when {
            completada -> "Completada"
            !activa -> "Inactiva"
            else -> "Pendiente"
        }
    }
    
    fun getDiferenciiaPresupuesto(): Double {
        return presupuestoEstimado - gastoReal
    }
}
