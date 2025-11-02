package com.example.cafeteria.Presenter

class MainContract {
    interface View {
        fun mostrarVariedades(nombres: List<String>)
        fun navegarADetalle(idCafe: Int)
        fun mostrarMensaje(texto: String)
    }


    interface Presenter {
        fun iniciar()
        fun onCafeSeleccionado(posicion: Int)
        fun onVerDetalles()
    }
}