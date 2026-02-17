package com.blog.BloggingProject.model;


import jakarta.persistence.*;  // JPA annotations for database mapping
import jakarta.validation.constraints.NotBlank;


// This class represents the "Post_Entity" table in the database
@Entity
public class Post_Entity {

    // Primary key for the post table(id)
   @Id
   // Auto-generates the primary key value (auto-increment)
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private int id;

    @NotBlank(message = "Title cannot be empty")
    @Column(name="Title")  // Maps to the "Title" column in DB
    private String title;


    // Main body/content of the blog post - must not be blank
    @NotBlank(message = "Content cannot be empty")
    @Column(name="Content") // Maps to the "Content" column in DB
    private String content;


    // Author name - must not be blank
    @NotBlank(message = "Author cannot be empty")
    @Column(name="Author")  // Maps to the "Author" column in DB
    private String author;

    // Date of the blog post (as a String for now)
    // I can later change it to LocalDate for better date handling
    @Column(name="Date")   // Maps to the "Date" column in DB
    private String date;

    // Parameterized constructor - lets us create a Post object with all values
    public Post_Entity(int id, String title, String content, String author, String date) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.author = author;
        this.date = date;
    }

    // No-argument constructor - required by JPA for object creation
    public Post_Entity() {
    }

    // Getter and Setter methods to access and modify private fields
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }
}
