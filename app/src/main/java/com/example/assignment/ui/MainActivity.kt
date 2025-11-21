package com.example.assignment.ui

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.activity.ComponentActivity
import androidx.lifecycle.lifecycleScope
//import androidx.recyclerview.widget.LinearLayoutManager
//import androidx.recyclerview.widget.RecyclerView
import com.example.assignment.R
import com.example.assignment.data.Note
import com.example.assignment.data.NoteDatabase
import kotlinx.coroutines.launch
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.LinearLayoutManager
class MainActivity : ComponentActivity() {

    private lateinit var titleInput: EditText
    private lateinit var contentInput: EditText
    private lateinit var categoryInput: EditText
    private lateinit var saveButton: Button
    private lateinit var spinner: Spinner
    private lateinit var filterButton: Button
    private lateinit var showAllButton: Button
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: NoteAdapter

    private val db by lazy { NoteDatabase.getDatabase(this) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        titleInput = findViewById(R.id.inputTitle)
        contentInput = findViewById(R.id.inputContent)
        categoryInput = findViewById(R.id.inputCategory)
        saveButton = findViewById(R.id.btnSave)
        spinner = findViewById(R.id.spinnerCategories)
        filterButton = findViewById(R.id.btnFilter)
        showAllButton = findViewById(R.id.btnShowAll)
        recyclerView = findViewById(R.id.recyclerView)

        adapter = NoteAdapter { note ->
            val intent = Intent(this, NoteDetailsActivity::class.java)
            intent.putExtra("title", note.title)
            intent.putExtra("category", note.category)
            intent.putExtra("content", note.content)
            startActivity(intent)
        }

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        saveButton.setOnClickListener { saveNote() }
        filterButton.setOnClickListener {
            val selected = spinner.selectedItem.toString()
            loadNotesByCategory(selected)
        }
        showAllButton.setOnClickListener { loadAllNotes() }

        loadAllNotes()
        loadCategories()
    }

    private fun saveNote() {
        val title = titleInput.text.toString()
        val content = contentInput.text.toString()
        val category = categoryInput.text.toString()

        if (title.isEmpty() || content.isEmpty() || category.isEmpty()) {
            Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show()
            return
        }

        lifecycleScope.launch {
            db.noteDao().insertNote(
                Note(title = title, content = content, category = category)
            )
            loadAllNotes()
            loadCategories()
        }
    }

    private fun loadAllNotes() {
        lifecycleScope.launch {
            adapter.submitList(db.noteDao().getAllNotes())
        }
    }

    private fun loadNotesByCategory(cat: String) {
        lifecycleScope.launch {
            adapter.submitList(db.noteDao().getNotesByCategory(cat))
        }
    }

    private fun loadCategories() {
        lifecycleScope.launch {
            val categories = db.noteDao().getAllCategories()
            val adapter = ArrayAdapter(
                this@MainActivity,
                android.R.layout.simple_spinner_item,
                categories
            )
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            spinner.adapter = adapter
        }
    }
}
