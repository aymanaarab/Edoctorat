package com.rh.edoctorat_backend.dtos;

import com.rh.edoctorat_backend.models.Professeur;

import java.util.List;

public class ProfesseurResponseDTO {
    private int count;
    private String next;
    private String previous;
    private List<ProfesseurDTO> results;

    public ProfesseurResponseDTO(int count, String next, String previous, List<ProfesseurDTO> results) {
        this.count = count;
        this.next = next;
        this.previous = previous;
        this.results = results;
    }

    // Getters and Setters
    public int getCount() { return count; }
    public void setCount(int count) { this.count = count; }

    public String getNext() { return next; }
    public void setNext(String next) { this.next = next; }

    public String getPrevious() { return previous; }
    public void setPrevious(String previous) { this.previous = previous; }

    public List<ProfesseurDTO> getResults() { return results; }
    public void setResults(List<ProfesseurDTO> results) { this.results = results; }
}
