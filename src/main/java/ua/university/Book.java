package ua.university;

import java.util.List;

public class Book {
    final int date;
    final String title;
    final String author;
    List<String> tags;
    public Book(int date, String title, String author) {
        this.date = date;
        this.title = title;
        this.author = author;
    }
    public Book(int date, String title, String author, List<String> tags) {
        this.date = date;
        this.title = title;
        this.author = author;
        this.tags = tags;
    }
    public int getDate() {
        return date;
    }
    public String getTitle() {
        return title;
    }
    public String getAuthor() {
        return author;
    }
    public List<String> getTags() {
        return tags;
    }

    @Override
    public String toString() {
        return "Book{" +
                "date=" + date +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", tags=" + tags +
                '}';
    }
}
