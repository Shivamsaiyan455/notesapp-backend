package com.example.demo.controller;

import com.example.demo.model.Note;
import com.example.demo.service.NoteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/notes")
public class NoteController {

    private final NoteService noteService;

    public NoteController(NoteService noteService) {
        this.noteService = noteService;
    }

    // Get all notes
    @GetMapping
    public List<Note> getAllNotes() {
        return noteService.getAllNotes();
    }

    // Get note by ID
    @GetMapping("/{id}")
    public Note getNoteById(@PathVariable("id") Long id) {
        return noteService.getNoteById(id)
                .orElseThrow(() -> new RuntimeException("Note not found with id " + id));
    }

    // Create note with share link
    @PostMapping
    public Note saveNote(@RequestBody Note note) {
        note.setShareLink(UUID.randomUUID().toString()); // generate unique share link
        return noteService.saveNote(note);
    }

    // Delete note
    @DeleteMapping("/{id}")
    public void deleteNote(@PathVariable("id") Long id) {
        noteService.deleteNote(id);
    }

    // Update note
    @PutMapping("/{id}")
    public Note updateNote(@PathVariable("id") Long id, @RequestBody Note note) {
        return noteService.getNoteById(id).map(existingNote -> {
            existingNote.setTitle(note.getTitle());
            existingNote.setContent(note.getContent());
            return noteService.saveNote(existingNote);
        }).orElseThrow(() -> new RuntimeException("Note not found with id " + id));
    }

    // Get note by share link (FIXED)
    @GetMapping("/share/{shareLink}")
    public Note getNoteByShareLink(@PathVariable("shareLink") String shareLink) {
        return noteService.getNoteByShareLink(shareLink)
                .orElseThrow(() -> new RuntimeException("Note not found with share link " + shareLink));
    }
}
