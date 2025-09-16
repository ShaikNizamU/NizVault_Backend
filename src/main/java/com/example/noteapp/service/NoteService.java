package com.example.noteapp.service;

import com.example.noteapp.model.Note;
import com.example.noteapp.repository.NoteRepository;
import com.example.noteapp.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class NoteService {

    private final NoteRepository repo;

    public NoteService(NoteRepository repo) {
        this.repo = repo;
    }

    public Note createNote(Note note) {
        return repo.save(note);
    }

    public List<Note> getAllNotes() {
        return repo.findAll();
    }

    public Note getNoteById(Long id) {
        return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Note not found with id " + id));
    }

    public Note updateNote(Long id, Note noteDetails) {
        Note note = getNoteById(id);
        note.setTitle(noteDetails.getTitle());
        note.setContent(noteDetails.getContent());
        return repo.save(note);
    }

    public void deleteNote(Long id) {
        Note note = getNoteById(id);
        repo.delete(note);
    }
}
