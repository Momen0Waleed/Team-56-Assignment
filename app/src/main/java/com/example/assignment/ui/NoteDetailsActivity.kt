package com.example.assignment.ui

import android.os.Bundle
import android.widget.TextView
import androidx.activity.ComponentActivity
import com.example.assignment.R

class NoteDetailsActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_note_details)

        findViewById<TextView>(R.id.detailTitle).text = intent.getStringExtra("title")
        findViewById<TextView>(R.id.detailCategory).text = intent.getStringExtra("category")
        findViewById<TextView>(R.id.detailContent).text = intent.getStringExtra("content")
    }
}

