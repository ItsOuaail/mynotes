package com.example.mynotes;

import com.example.mynotes.model.Note;

import java.util.ArrayList;
import java.util.List;

public class NoteStorage {
    private static List<Note> notes = new ArrayList<>();

    public static void addNote(Note note) {
        notes.add(note);
    }

    public static List<Note> getNotes() {
        return notes;
    }

    public static void clearNotes() {
        notes.clear();
    }
}