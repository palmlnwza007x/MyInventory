package com.koravit.myinventory

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText

class AddEditActivity : AppCompatActivity() {

    private lateinit var etName: TextInputEditText
    private lateinit var etPrice: TextInputEditText
    private lateinit var etQuantity: TextInputEditText
    private lateinit var btnSave: Button
    private lateinit var dbHelper: DatabaseHelper
    private var product: Product? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_edit)

        dbHelper = DatabaseHelper(this)
        etName = findViewById(R.id.etName)
        etPrice = findViewById(R.id.etPrice)
        etQuantity = findViewById(R.id.etQuantity)
        btnSave = findViewById(R.id.btnSave)

        product = intent.getSerializableExtra("PRODUCT") as? Product

        if (product != null) {
            supportActionBar?.title = "Edit Product"
            etName.setText(product?.name)
            etPrice.setText(product?.price.toString())
            etQuantity.setText(product?.quantity.toString())
        } else {
            supportActionBar?.title = "Add Product"
        }

        btnSave.setOnClickListener {
            saveProduct()
        }
    }

    private fun saveProduct() {
        val name = etName.text.toString().trim()
        val priceStr = etPrice.text.toString().trim()
        val quantityStr = etQuantity.text.toString().trim()

        if (name.isEmpty() || priceStr.isEmpty() || quantityStr.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            return
        }

        val price = priceStr.toDoubleOrNull() ?: 0.0
        val quantity = quantityStr.toIntOrNull() ?: 0

        if (product == null) {
            val newProduct = Product(name = name, price = price, quantity = quantity)
            val id = dbHelper.insertProduct(newProduct)
            if (id > -1) {
                Toast.makeText(this, "Product added successfully", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "Failed to add product", Toast.LENGTH_SHORT).show()
            }
        } else {
            product?.let {
                it.name = name
                it.price = price
                it.quantity = quantity
                val rows = dbHelper.updateProduct(it)
                if (rows > 0) {
                    Toast.makeText(this, "Product updated successfully", Toast.LENGTH_SHORT).show()
                    finish()
                } else {
                    Toast.makeText(this, "Failed to update product", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}