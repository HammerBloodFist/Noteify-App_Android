package com.example.noteify

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.noteify.data.Note
import com.example.noteify.data.NoteDatabase
import kotlinx.coroutines.launch

class NoteEditorActivity : AppCompatActivity() {

    private lateinit var db: NoteDatabase
    private var noteId: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_note_editor)

        db = NoteDatabase.getDatabase(this)

        val etTitle = findViewById<EditText>(R.id.etTitle)
        val etContent = findViewById<EditText>(R.id.etContent)
        val btnSave = findViewById<Button>(R.id.btnSave)

        noteId = intent.getIntExtra("note_id", 0)
        etTitle.setText(intent.getStringExtra("note_title") ?: "")
        etContent.setText(intent.getStringExtra("note_content") ?: "")

        btnSave.setOnClickListener {
            val title = etTitle.text.toString().trim()
            val content = etContent.text.toString().trim()

            if (title.isEmpty()) {
                Toast.makeText(this, "Title cannot be empty", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            lifecycleScope.launch {
                if (noteId == 0) {
                    db.noteDao().insert(Note(title = title, content = content))
                } else {
                    db.noteDao().update(Note(id = noteId, title = title, content = content))
                }
            }
            Toast.makeText(this, "Note saved!", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}