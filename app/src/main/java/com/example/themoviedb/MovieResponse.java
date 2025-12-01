package com.example.themoviedb;

import java.util.List;

public class MovieResponse {
    private List<Movie> results;
    private int page;
    private int total_pages;

    public List<Movie> getResults() { return results; }
    public int getPage() { return page; }
    public int getTotalPages() { return total_pages; }
}
