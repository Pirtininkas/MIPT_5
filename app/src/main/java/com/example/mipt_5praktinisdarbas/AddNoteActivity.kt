package com.example.mipt_5praktinisdarbas

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.mipt_5praktinisdarbas.ui.theme.MIPT_5PraktinisdarbasTheme


class AddNoteActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("AddNoteActivity", "onCreate iskviestas")
        setContent {
            MIPT_5PraktinisdarbasTheme {
                AddNote()
            }
        }
        }
    }


    @Composable
    fun AddNote() {
        Log.d("AddNoteActivity", "addNote iskviestas" )
        var name by remember { mutableStateOf("") }
        var content by remember { mutableStateOf("") }
        val context = LocalContext.current

        Column(modifier = Modifier
            .padding(16.dp)
            .fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            //pavadinimas
            TextField(
                value = name,
                onValueChange = { name = it },
                placeholder = { Text("Pavadinimas") },
                modifier = Modifier.fillMaxWidth()
            )
            //turinys
            TextField(
                value = content,
                onValueChange = { content = it },
                placeholder = { Text("Turinys") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp)

            )
            //issaugojimas
            Button(onClick = {
                if (name.isBlank()){
                    Toast.makeText(context,"Prašome įvesti pavadinimą", Toast.LENGTH_SHORT).show()
                }
                else if(content.isBlank()){
                    Toast.makeText(context,"Prašome įvesti turinį", Toast.LENGTH_SHORT).show()
                }
                else{
                    Logika.addNote(context, NoteInfo(name, content))
                    (context as? ComponentActivity)?.finish()
                }
            }) {
                Text("Išsaugoti")
            }
        }
    }



