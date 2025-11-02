package com.example.cafeteria.Presenter

import com.example.cafeteria.Model.VariedadCafe
class DetailContract {
    interface View {
        fun mostrarDetalles(cafe: VariedadCafe)
        fun mostrarTotal(total: String)
        fun mostrarError(mensaje: String)
        fun ocultarError()
    }


    interface Presenter {
        fun cargarCafe(id: Int)
        fun onCantidadCambiada(cantidadTexto: String)
    }
}