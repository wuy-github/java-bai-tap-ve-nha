package vn.edu.fu.pojo;

import javax.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity // Đánh dấu đây là một thực thể [cite: 240]
@Table(name = "STUDENTS") // Ánh xạ tới bảng STUDENTS [cite: 241]
public class Student {

    @Id // Đánh dấu khóa chính [cite: 242]
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Tự động tăng ID
    @Column(name = "id")
    private int id;

    private String firstName;
    private String lastName;
    private int marks;

    // Mối quan hệ một-nhiều: Một Student có nhiều Book [cite: 258]
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "student_id") // Khóa ngoại trong bảng BOOKS
    private Set<Book> books = new HashSet<>();

    // Constructors, Getters và Setters
    public Student() {}
    public Student(String firstName, String lastName, int marks) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.marks = marks;
    }
    // ... (Tạo getters và setters cho tất cả các trường)

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public int getMarks() { return marks; }
    public void setMarks(int marks) { this.marks = marks; }
    public Set<Book> getBooks() { return books; }
    public void setBooks(Set<Book> books) { this.books = books; }
}