package com.example.mynotes.adapter;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.example.mynotes.R;
import com.example.mynotes.model.Note;

import java.util.List;

public class NoteAdapter extends BaseAdapter {
    private Context context;
    private List<Note> notes;

    public NoteAdapter(Context context, List<Note> notes) {
        this.context = context;
        this.notes = notes;
    }

    @Override
    public int getCount() {
        return notes.size();
    }

    @Override
    public Object getItem(int position) {
        return notes.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.note_item, parent, false);
        }

        Note note = notes.get(position);

        TextView nameTextView = convertView.findViewById(R.id.noteNameTextView);
        TextView dateTextView = convertView.findViewById(R.id.noteDateTextView);

        nameTextView.setText(note.getNom());
        dateTextView.setText(note.getDate());

        // Couleur distinctive selon la priorité
        switch (note.getPriorite()) {
            case "Haute":
                convertView.setBackgroundColor(Color.parseColor("#FFCCCC")); // Rouge clair
                break;
            case "Moyenne":
                convertView.setBackgroundColor(Color.parseColor("#FFFFCC")); // Jaune clair
                break;
            case "Basse":
                convertView.setBackgroundColor(Color.parseColor("#CCFFCC")); // Vert clair
                break;
        }

        return convertView;
    }
}