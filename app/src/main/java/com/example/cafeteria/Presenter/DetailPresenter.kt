package com.example.cafeteria.Presenter
import com.example.cafeteria.Model.CafeteriaModel
import com.example.cafeteria.Model.VariedadCafe

class DetailPresenter(private val view: DetailContract.View) : DetailContract.Presenter {
    private val repository = CafeteriaModel()
    private var cafeActual: VariedadCafe? = null

    override fun cargarCafe(id: Int) {
        cafeActual = repository.obtenerCafePorId(id)
        cafeActual?.let { view.mostrarDetalles(it) } ?: run { view.mostrarError("Café no encontrado") }
        view.mostrarTotal("$0.00")
    }

    override fun onCantidadCambiada(cantidadTexto: String) {
        // Validaciones adicionales:
        // - Campo vacío -> total $0.00
        // - No numérico -> mostrar error
        // - Número negativo -> mostrar error
        // - Mayor que stock -> mostrar error de stock
        val cafe = cafeActual ?: run {
            view.mostrarError("Café no cargado")
            return
        }

        val texto = cantidadTexto.trim()
        if (texto.isEmpty()) {
            view.ocultarError()
            view.mostrarTotal("$0.00")
            return
        }

        val cantidad = texto.toIntOrNull()
        if (cantidad == null) {
            view.mostrarError("Ingrese un número válido")
            view.mostrarTotal("$0.00")
            return
        }

        if (cantidad < 0) {
            view.mostrarError("La cantidad no puede ser negativa")
            view.mostrarTotal("$0.00")
            return
        }

        if (cantidad == 0) {
            view.ocultarError()
            view.mostrarTotal("$0.00")
            return
        }

        if (cantidad > cafe.stock) {
            view.mostrarError("Stock insuficiente. Máximo: ${cafe.stock}")
            view.mostrarTotal("$0.00")
            return
        }

        // cantidad válida
        view.ocultarError()
        val total = cantidad * cafe.precio
        view.mostrarTotal(String.format("$%.2f", total))
    }

}