package com.distribuida.app.vaadin.model;

public class RecommendDto {

    private Integer id;
    private String bookTitle;
    private String recommendation;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getBookTitle() { return bookTitle; }
    public void setBookTitle(String bookTitle) { this.bookTitle = bookTitle; }

    public String getRecommendation() { return recommendation; }
    public void setRecommendation(String recommendation) { this.recommendation = recommendation; }
}
