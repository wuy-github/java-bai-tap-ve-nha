package vn.edu.fu.pojo;

import javax.persistence.*;

@Entity // Đánh dấu đây là một thực thể [cite: 240]
@Table(name = "BOOKS") // Ánh xạ tới bảng BOOKS [cite: 241]
public class Book {

    @Id // Đánh dấu khóa chính [cite: 242]
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Tự động tăng ID
    private Long id;

    private String title;
    private String author;
    private String isbn;

    // Constructors, Getters và Setters
    public Book() {}
    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
    }
    // ... (Tạo getters và setters cho tất cả các trường)

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
}