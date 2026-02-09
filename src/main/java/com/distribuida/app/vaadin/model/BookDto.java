package com.distribuida.app.vaadin.model;

public class BookDto {

    private String isbn;
    private String title;
    private Double price;
    private Integer inventorySold;
    private Integer inventorySupplied;

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public Integer getInventorySold() { return inventorySold; }
    public void setInventorySold(Integer inventorySold) { this.inventorySold = inventorySold; }

    public Integer getInventorySupplied() { return inventorySupplied; }
    public void setInventorySupplied(Integer inventorySupplied) { this.inventorySupplied = inventorySupplied; }
}
