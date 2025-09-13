package com.upn.movilapp3431.viewmodels

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.google.firebase.Firebase
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.ValueEventListener
import com.google.firebase.database.database
import com.upn.movilapp3431.entities.Pelicula

class PeliculasListViewModel : ViewModel() {
    val peliculas = mutableStateListOf<Pelicula>()
    var isLoading by mutableStateOf(false)
    var hasError by mutableStateOf(false)

    private val database = Firebase.database
    private val contactsRef = database.getReference("peliculas")

    private var initialized = false

    init {
        loadPeliculas()
    }

    private fun loadPeliculas() {
        isLoading = true

        contactsRef.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(dataSnapshot: DataSnapshot) {
                val tempContacts = mutableListOf<Pelicula>()
                for (item in dataSnapshot.children) {
                    Log.d("MAIN_APP", "Value is: $item")
                    val contact = item.getValue(Pelicula::class.java)
                    tempContacts.add(contact!!)
                }

                peliculas.addAll(tempContacts)
                isLoading = false

                Log.d("MAIN_APP", "Value is: ${peliculas.size}")
            }

            override fun onCancelled(error: DatabaseError) {
                Log.e("MAIN_APP", "Failed to read value.", error.toException())
                isLoading = false
                hasError = true
            }
        })
    }




}