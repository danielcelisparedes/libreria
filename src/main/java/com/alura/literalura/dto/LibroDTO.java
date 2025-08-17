package com.alura.literalura.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class LibroDTO {

    private String title;
    private List<AutorDTO> authors;
    private List<String> languages;
    private int download_count;

    public String getTitle() {
        return title;
    }

    public List<AutorDTO> getAuthors() {
        return authors;
    }

    public List<String> getLanguages() {
        return languages;
    }

    public int getDownload_count() {
        return download_count;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthors(List<AutorDTO> authors) {
        this.authors = authors;
    }

    public void setLanguages(List<String> languages) {
        this.languages = languages;
    }

    public void setDownload_count(int download_count) {
        this.download_count = download_count;
    }
}

