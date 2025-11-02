package com.example.cafeteria.Presenter
import com.example.cafeteria.Model.CafeteriaModel
import com.example.cafeteria.Model.VariedadCafe

class MainPresenter(private val view: MainContract.View): MainContract.Presenter {

    private val repository = CafeteriaModel()
    private var listaCafes: List<VariedadCafe> = emptyList()
    private var indiceSeleccionado: Int = 0

    override fun iniciar() {
        listaCafes = repository.obtenerVariedadesDeCafe()
        view.mostrarVariedades(listaCafes.map { it.nombre })
    }

    override fun onCafeSeleccionado(posicion: Int) {
        if (posicion in listaCafes.indices) {
            indiceSeleccionado = posicion
        }
    }

    override fun onVerDetalles() {
        val cafe = listaCafes.getOrNull(indiceSeleccionado)
        if (cafe != null) {
            view.navegarADetalle(cafe.id)
        } else {
            view.mostrarMensaje("Seleccione una variedad de café.")
        }
    }

}