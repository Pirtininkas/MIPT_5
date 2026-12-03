package com.example.mipt_5praktinisdarbas


import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import com.example.mipt_5praktinisdarbas.ui.theme.MIPT_5PraktinisdarbasTheme
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FloatingActionButton
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


class MainActivity : ComponentActivity() {
    private var notes by mutableStateOf(listOf<NoteInfo>())
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MIPT_5PraktinisdarbasTheme {
                    MainScreen(notes)
                }
            }
        }
    // https://developer.android.com/guide/components/activities/activity-lifecycle
    //kad naujas note atsirastu vartotojo ekrane mes parefreshinam sarasa su "notes =" ir matom nauja uzrasa
    override fun onResume(){
        super.onResume()
        Log.d("MainActivity", "onResume iskviestas")
        notes = Logika.loadNotes(this)

    }
    }

//https://www.geeksforgeeks.org/kotlin/start-a-new-activity-using-intent-in-android-using-jetpack-compose/ sitas padejo
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(notesList: List<NoteInfo>) {
    Log.d("MainActivity", "MainScreen iskviestas")
    var menuExpanded by remember { mutableStateOf(false) }
    //per paieskas issiaiskinau, kad context leidzia programai pasiekti operacine sistema ir leidzia
    //skirtingiems elementams vienas kita pasiekti per Intent objekta
    val context = LocalContext.current


    Scaffold(
        topBar = {//https://developer.android.com/develop/ui/compose/components/app-bars
            //MENIU KURIAME YRA PAVADINIMAS IR ISTRYNIMO FUNKCIJA,
            //Zinau kad uzduotyje prasoma dvieju pasirinkimu, taciau juos atskyriau nes man atrode patraukliau
            TopAppBar(
                title = {Text("Užrašai")},
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary,
                ),
                actions = {
                    Box{
                        IconButton(onClick = {menuExpanded = true}) {
                            Icon(
                                imageVector = Icons.Default.MoreVert,
                                contentDescription = "Meniu"
                            )
                        }
                        DropdownMenu(
                            expanded = menuExpanded,
                            onDismissRequest = {menuExpanded = false}
                        ) {
                            DropdownMenuItem(
                                text = {Text("Ištrinti užrašą")},
                                onClick = {
                                    menuExpanded = false
                                    context.startActivity(Intent(context, DeleteNoteActivity::class.java))
                                }
                            )
                        }
                    }
                }
            )
        },
        //UZRASO PRIDEJIMO MYGTUKAS
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    context.startActivity(Intent(context, AddNoteActivity::class.java))
                }
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Sukurti užrašą"
                )
            }
        }
    ){innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        )
        LazyVerticalGrid (
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ){
            items(notesList){NoteCard(note = it)}//si dalis iskviecia kiekvieno uzraso informacija
                                                    //ir perduoda "NoteCard" funkcijai kad apipavidalintu
        }
    }
}
@Composable
//"note" pasako kaip viduje funkcijos vadinsis kintamasis, naudojantis "NoteInfo" duomenis
fun NoteCard(note: NoteInfo) {
    Log.d("MainActivity", "NoteCard iskviestas")
    //https://developer.android.com/develop/ui/compose/components/card
    //labai padejo sis nuostabus puslapis
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 200.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(
            modifier = Modifier.padding(12.dp)
        ) {
            //antraste
            Text(
                text = note.name,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(6.dp))
            //turinys
            Text(
                text = note.content,
                fontSize = 14.sp,
                maxLines = 5,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MIPT_5PraktinisdarbasTheme {
        MainScreen(listOf(NoteInfo("Pavyzdys", "Pavyzdinis turinys")))
    }
}