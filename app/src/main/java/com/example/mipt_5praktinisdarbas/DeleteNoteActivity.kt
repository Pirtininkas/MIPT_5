package com.example.mipt_5praktinisdarbas

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.mipt_5praktinisdarbas.ui.theme.MIPT_5PraktinisdarbasTheme

class DeleteNoteActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("DeleteNoteActivity", "onCreate iskviestas")
        setContent {
            MIPT_5PraktinisdarbasTheme {
                DeleteNote()
            }
        }
    }
}

@Composable
fun DeleteNote() {
    Log.d("DeleteNoteActivity", "DeleteNote iskviestas")
    val context = LocalContext.current
    val notes = Logika.loadNotes(context)

    Column(modifier = Modifier
        .padding(16.dp)
        .fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (notes.isEmpty()) {
            Text("Užrašų nėra")
        }
        notes.forEachIndexed { index, note ->
            Row {
                Text(note.name, modifier = Modifier.weight(1f))
                Button(onClick = {
                    Logika.deleteNote(context, index)
                    (context as? ComponentActivity)?.finish()
                }) {
                    Text("Ištrinti")
                }
            }
        }
    }
}