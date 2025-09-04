package com.example.demo.service;

import com.example.demo.model.Note;
import com.example.demo.repository.NoteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class NoteService {

    private final NoteRepository noteRepository;

    public NoteService(NoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }

    // Get all notes
    public List<Note> getAllNotes() {
        return noteRepository.findAll();
    }

    // Save or update note
    public Note saveNote(Note note) {
        return noteRepository.save(note);
    }

    // Delete note
    public void deleteNote(Long id) {
        noteRepository.deleteById(id);
    }

    // Get note by ID
    public Optional<Note> getNoteById(Long id) {
        return noteRepository.findById(id);
    }

    // Get note by share link
    public Optional<Note> getNoteByShareLink(String shareLink) {
        return noteRepository.findByShareLink(shareLink);
    }
}
