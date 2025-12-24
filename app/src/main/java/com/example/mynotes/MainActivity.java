package com.example.mynotes;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.mynotes.adapter.NoteAdapter;
import com.example.mynotes.database.DatabaseHelper;
import com.example.mynotes.model.Note;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private ListView notesListView;
    private Button addButton;
    private List<Note> notesList;
    private NoteAdapter adapter;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialiser la base de données
        dbHelper = new DatabaseHelper(this);

        // Initialiser les vues
        notesListView = findViewById(R.id.notesListView);
        addButton = findViewById(R.id.addButton);

        // Initialiser la liste de notes
        notesList = new ArrayList<>();

        // Créer l'adaptateur
        adapter = new NoteAdapter(this, notesList);
        notesListView.setAdapter(adapter);

        // Charger les notes depuis la base de données
        loadNotes();

        // Bouton ajouter
        addButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, AddNoteActivity.class);
                startActivity(intent);
            }
        });

        // Clic sur une note pour voir les détails
        notesListView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Note note = notesList.get(position);
                Intent intent = new Intent(MainActivity.this, DetailsNoteActivity.class);
                intent.putExtra("note", note);
                startActivity(intent);
            }
        });

        // Clic long pour supprimer
        notesListView.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                showDeleteDialog(position);
                return true;
            }
        });
    }

    private void loadNotes() {
        notesList.clear();
        notesList.addAll(dbHelper.getAllNotes());
        adapter.notifyDataSetChanged();
    }

    private void showDeleteDialog(final int position) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Supprimer la note");
        builder.setMessage("Voulez-vous vraiment supprimer cette note ?");

        builder.setPositiveButton("Supprimer", (dialog, which) -> {
            Note note = notesList.get(position);
            dbHelper.deleteNote(note.getNom());
            loadNotes();
            Toast.makeText(MainActivity.this, "Note supprimée", Toast.LENGTH_SHORT).show();
        });

        builder.setNegativeButton("Annuler", null);
        builder.show();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadNotes();
    }

    @Override
    public boolean onCreateOptionsMenu(android.view.Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(android.view.MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_delete_all) {
            showDeleteAllDialog();
            return true;
        } else if (id == R.id.action_about) {
            showAboutDialog();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    private void showDeleteAllDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Supprimer toutes les notes");
        builder.setMessage("Voulez-vous vraiment supprimer TOUTES les notes ?");

        builder.setPositiveButton("Supprimer tout", (dialog, which) -> {
            dbHelper.deleteAllNotes();
            loadNotes();
            Toast.makeText(MainActivity.this, "Toutes les notes ont été supprimées", Toast.LENGTH_SHORT).show();
        });

        builder.setNegativeButton("Annuler", null);
        builder.show();
    }

    private void showAboutDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("À propos de MyNotes");
        builder.setMessage("MyNotes v1.0\n\nApplication de gestion de notes personnelles.\n\nFonctionnalités:\n• Ajouter des notes\n• Consulter les détails\n• Supprimer des notes\n• Prendre des photos\n• Persistance des données");
        builder.setPositiveButton("OK", null);
        builder.show();
    }
}