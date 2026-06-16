package model;

import utils.DataValid;

public class Book {
    private final String id;
    private String title,author,genre;
    private int pubYear;
    private int quantity;
    private int borrowCount;

    public Book(String id, String title, String author, String genre, int pubYear, int quantity) {
        this.id = DataValid.nonblank(id);
        setTitle(title);
        setAuthor(author);
        setGenre(genre);
        setPubYear(pubYear);
        setQuantity(quantity);
        this.borrowCount = 0;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = DataValid.nonblank(title);
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = DataValid.nonblank(author);
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = DataValid.nonblank(genre);
    }

    public int getPubYear() {
        return pubYear;
    }

    public void setPubYear(int pubYear) {
        this.pubYear = DataValid.validYear(pubYear,1440,2026);
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getBorrowCount() {
        return borrowCount;
    }

    public void setBorrowCount(int borrowCount) {
        this.borrowCount = DataValid.noNegative(borrowCount);
    }

    public boolean isAvailable(){
        return (this.quantity-this.borrowCount)>0;
    }

    public String getStatus(){
        return isAvailable() ? "AVAILABLE": "OUT OF STOCK";
    }
}
