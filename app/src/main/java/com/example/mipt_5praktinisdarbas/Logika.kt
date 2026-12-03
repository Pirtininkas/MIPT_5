package com.example.mipt_5praktinisdarbas

import android.content.Context
import android.util.Log
import org.json.JSONArray
import org.json.JSONObject
import androidx.core.content.edit

//cia jau kancia buvo aiskintis

//https://www.geeksforgeeks.org/kotlin/android-save-arraylist-to-sharedpreferences-with-kotlin/
//
object Logika {
    private const val TAG = "Logika"
    private const val PREFS = "noteData"
    private const val KEY = "notes"

    fun loadNotes(context: Context): List<NoteInfo> {
        Log.d(TAG, "loadNotes iškviestas")
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val array = JSONArray(prefs.getString(KEY, "[]"))
        return List(array.length()) { i ->
            val obj = array.getJSONObject(i)
            NoteInfo(obj.getString("name"), obj.getString("content"))
        }
    }

    fun addNote(context: Context, newNote: NoteInfo) {
        Log.d(TAG, "addNote iškviestas")
        saveNotes(context, loadNotes(context) + newNote)
    }

    fun deleteNote(context: Context, index: Int) {
        Log.d(TAG, "deleteNote iškviestas")
        val notes = loadNotes(context).toMutableList()
        if (index in notes.indices) {
            notes.removeAt(index)
            saveNotes(context, notes)
        }
    }

    private fun saveNotes(context: Context, notes: List<NoteInfo>) {
        Log.d(TAG, "saveNotes iškviestas")
        val array = JSONArray()
        notes.forEach {
            array.put(JSONObject().put("name", it.name).put("content", it.content))
        }
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit {
                putString(KEY, array.toString())
            }
    }
}