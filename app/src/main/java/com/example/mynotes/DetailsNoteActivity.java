package com.example.mynotes;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.mynotes.model.Note;

public class DetailsNoteActivity extends AppCompatActivity {
    private TextView nameTextView, descriptionTextView, dateTextView, priorityTextView;
    private Button backButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details_note);

        // Initialiser les vues
        nameTextView = findViewById(R.id.detailNameTextView);
        descriptionTextView = findViewById(R.id.detailDescriptionTextView);
        dateTextView = findViewById(R.id.detailDateTextView);
        priorityTextView = findViewById(R.id.detailPriorityTextView);
        backButton = findViewById(R.id.backButton);

        // Récupérer la note
        Note note = (Note) getIntent().getSerializableExtra("note");

        if (note != null) {
            nameTextView.setText(note.getNom());
            descriptionTextView.setText(note.getDescription());
            dateTextView.setText(note.getDate());
            priorityTextView.setText(note.getPriorite());
        }

        // Bouton retour
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}