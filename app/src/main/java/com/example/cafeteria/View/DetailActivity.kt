package com.example.cafeteria.View

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.cafeteria.R
import com.example.cafeteria.Model.VariedadCafe
import com.example.cafeteria.Presenter.DetailContract
import com.example.cafeteria.Presenter.DetailPresenter

class DetailActivity : AppCompatActivity(),DetailContract.View {
    companion object {
        const val EXTRA_CAFE_ID = "CAFE_ID"
    }

    private lateinit var presenter: DetailContract.Presenter
    private lateinit var tvNombre: TextView
    private lateinit var tvDescripcion: TextView
    private lateinit var tvPrecio: TextView
    private lateinit var tvStock: TextView
    private lateinit var etCantidad: EditText
    private lateinit var tvTotal: TextView
    private lateinit var tvError: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detail)

        tvNombre = findViewById(R.id.tvNombre)
        tvDescripcion = findViewById(R.id.tvDescripcion)
        tvPrecio = findViewById(R.id.tvPrecio)
        tvStock = findViewById(R.id.tvStock)
        etCantidad = findViewById(R.id.etCantidad)
        tvTotal = findViewById(R.id.tvTotal)
        tvError = findViewById(R.id.tvError)

        presenter = DetailPresenter(this)

        val idCafe = intent.getIntExtra(EXTRA_CAFE_ID, -1)
        presenter.cargarCafe(idCafe)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        etCantidad.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                presenter.onCantidadCambiada(s?.toString() ?: "")
            }
        })

    }

    override fun mostrarDetalles(cafe: VariedadCafe) {
        tvNombre.text = cafe.nombre
        tvDescripcion.text = cafe.descripcion
        tvPrecio.text = String.format("Precio: $%.2f", cafe.precio)
        tvStock.text = "Stock: ${cafe.stock}"
    }

    override fun mostrarTotal(total: String) {
        tvTotal.text = "Total: $total"
    }

    override fun mostrarError(mensaje: String) {
        tvError.text = mensaje
        tvError.visibility = android.view.View.VISIBLE
    }

    override fun ocultarError() {
        tvError.visibility = android.view.View.GONE
    }
}