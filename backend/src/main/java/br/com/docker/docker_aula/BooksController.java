package br.com.docker.docker_aula;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.websocket.server.PathParam;

@RestController
@RequestMapping("/books")
public class BooksController {

    public List<Book> booksList = Arrays.asList(
            new Book(1L, "Effective Java"),
            new Book(2L, "Java: The Complete Reference"),
            new Book(3L, "Head First Java"),
            new Book(4L, "Java Concurrency in Practice"),
            new Book(5L, "Clean Code com Java"),
            new Book(6L, "Java Performance: The Definitive Guide"),
            new Book(7L, "Beginning Programming with Java For Dummies"),
            new Book(8L, "Modern Java in Action"),
            new Book(9L, "Java 8 in Action"),
            new Book(10L, "Spring in Action"));

    @GetMapping("")
    public List<Book> books() {
        return booksList;
    }

    @GetMapping("/{id}")
    public Book findById(@PathVariable("id") Long id) {
        return this.booksList.stream().filter(i -> i.getId() == id).findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Livro não encontrado"));
    }
}

class Book {
    Long id;
    String name;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Book(Long id, String name) {
        this.id = id;
        this.name = name;
    }
}
