package com.example.myapplicationfirestore2

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import com.google.firebase.firestore.FirebaseFirestore

class MainActivity : ComponentActivity() {

    private lateinit var editTextNombre: EditText
    private lateinit var btnAgregar: Button
    private lateinit var txtResultado: TextView

    //instancia a firestore
    private lateinit var db: FirebaseFirestore


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        //layout
        editTextNombre = findViewById(R.id.editTextNombre)
        btnAgregar = findViewById(R.id.btnAgregar)
        txtResultado = findViewById(R.id.txtResultado)
        db = FirebaseFirestore.getInstance()
        btnAgregar.setOnClickListener {
            val nombre = editTextNombre.text.toString().trim()
            if (nombre.isEmpty()) {
                Toast.makeText(
                    this,
                    "Debes ingresar obliogatoriamente el nombre",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }
            val data = hashMapOf(
                "nombre" to nombre,
                "timeStamp" to System.currentTimeMillis()
            )
            // Agrega un documento a la colección "personas"
            db.collection("personas").add(data).addOnSuccessListener { documentReference ->
                val successMessage = "Guardado con ID: ${documentReference.id}"
                Toast.makeText(this, successMessage, Toast.LENGTH_SHORT).show()
                txtResultado.text = successMessage
                editTextNombre.text.clear()
            }.addOnFailureListener { e ->
                val errorMessage = "Error al agregar: ${e.message}"
                Toast.makeText(this, errorMessage, Toast.LENGTH_SHORT).show()
                txtResultado.text = errorMessage
            }
        }
    }
}
