package com.koravit.myinventory

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var dbHelper: DatabaseHelper
    private lateinit var adapter: ProductAdapter
    private lateinit var recyclerView: RecyclerView
    private lateinit var tvNoProducts: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        dbHelper = DatabaseHelper(this)
        recyclerView = findViewById(R.id.recyclerView)
        tvNoProducts = findViewById(R.id.tvNoProducts)
        val fabAdd: FloatingActionButton = findViewById(R.id.fabAdd)

        adapter = ProductAdapter(
            emptyList(),
            onItemClick = { product ->
                val intent = Intent(this, AddEditActivity::class.java)
                intent.putExtra("PRODUCT", product)
                startActivity(intent)
            },
            onDeleteClick = { product ->
                showDeleteConfirmation(product)
            }
        )

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        fabAdd.setOnClickListener {
            val intent = Intent(this, AddEditActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        refreshList()
    }

    private fun refreshList() {
        val products = dbHelper.getAllProducts()
        if (products.isEmpty()) {
            tvNoProducts.visibility = View.VISIBLE
            recyclerView.visibility = View.GONE
        } else {
            tvNoProducts.visibility = View.GONE
            recyclerView.visibility = View.VISIBLE
        }
        adapter.updateData(products)
    }

    private fun showDeleteConfirmation(product: Product) {
        AlertDialog.Builder(this)
            .setTitle("Delete Product")
            .setMessage("Are you sure you want to delete ${product.name}?")
            .setPositiveButton("Yes") { _, _ ->
                dbHelper.deleteProduct(product.id)
                refreshList()
            }
            .setNegativeButton("No", null)
            .show()
    }
}