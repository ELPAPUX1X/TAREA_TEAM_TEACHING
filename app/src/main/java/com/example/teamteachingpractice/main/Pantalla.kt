package com.example.teamteachingpractice.main

import android.os.Bundle
import androidx.core.app.ComponentActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.mobileteamteaching.R
import com.example.teamteachingpractice.adapter.Character_Adapter
import com.example.teamteachingpractice.data.Characters
import com.example.teamteachingpractice.service.RetrofitInstance
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class Pantalla : ComponentActivity() {
    private val retrofitService by lazy {
        RetrofitInstance.getRetrofitService()
    }

    private lateinit var recyclerView: RecyclerView
    private val character = mutableListOf<Characters>()
    private lateinit var characterAdapter: Character_Adapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.pantallaweb)

        recyclerView = findViewById(R.id.recycler_view)
        characterAdapter = Character_Adapter(character)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter =characterAdapter

        fetch()
    }

    private fun fetch(){
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val respuesta = retrofitService.getCharacters()
                withContext(Dispatchers.Main){
                    character.clear()
                    character.addAll(respuesta)
                    characterAdapter.notifyDataSetChanged()
                }
            } catch (e: Exception){
                e.printStackTrace()
            }
        }
    }
}