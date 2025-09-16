package com.example.noteapp.dto;

public class NoteDto {
    private Long id;
    private String title;
    private String content;

    public NoteDto() {}
    public NoteDto(Long id, String title, String content) {
        this.id = id; this.title = title; this.content = content;
    }
    // getters & setters
}
