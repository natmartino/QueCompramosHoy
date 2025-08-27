package com.quecompramoshoy.app.ui

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import com.google.android.material.card.MaterialCardView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.quecompramoshoy.app.R

class MainActivity : AppCompatActivity() {

    private lateinit var toolbar: Toolbar
    private lateinit var cardNewList: MaterialCardView
    private lateinit var cardViewLists: MaterialCardView
    private lateinit var cardAddProduct: MaterialCardView
    private lateinit var cardFindStores: MaterialCardView
    private lateinit var fabAddList: FloatingActionButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initializeViews()
        setupToolbar()
        setupClickListeners()
    }

    private fun initializeViews() {
        toolbar = findViewById(R.id.toolbar)
        cardNewList = findViewById(R.id.cardNewList)
        cardViewLists = findViewById(R.id.cardViewLists)
        cardAddProduct = findViewById(R.id.cardAddProduct)
        cardFindStores = findViewById(R.id.cardFindStores)
        fabAddList = findViewById(R.id.fabAddList)
    }

    private fun setupToolbar() {
        setSupportActionBar(toolbar)
        supportActionBar?.title = getString(R.string.app_name)
    }

    private fun setupClickListeners() {
        cardNewList.setOnClickListener {
            showToast("Crear nueva lista de compras")
            // TODO: Navigate to CreateListActivity
        }

        cardViewLists.setOnClickListener {
            showToast("Ver todas las listas")
            // TODO: Navigate to ListsActivity
        }

        cardAddProduct.setOnClickListener {
            showToast("Añadir nuevo producto")
            // TODO: Navigate to AddProductActivity
        }

        cardFindStores.setOnClickListener {
            showToast("Buscar tiendas cercanas")
            // TODO: Navigate to StoresActivity
        }

        fabAddList.setOnClickListener {
            showToast("Crear lista rápida")
            // TODO: Show quick create list dialog
        }
    }

    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}
