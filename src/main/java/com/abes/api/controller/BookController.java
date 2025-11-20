package com.abes.api.controller;

import com.abes.api.model.Book;
import com.abes.api.repository.BookRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/books")
public class BookController {

    private final BookRepository repository;
    private final JdbcTemplate jdbcTemplate;

    public BookController(BookRepository repository, JdbcTemplate jdbcTemplate) {
        this.repository = repository;
        this.jdbcTemplate = jdbcTemplate;
    }

    // GET /books/all → renvoie tous les livres
    @GetMapping("/all")
    public Iterable<Book> getAllBooks() {
        return repository.findAll();
    }

    // GET /books/one/{id} → renvoie un livre selon l’ID
    @GetMapping("/one/{id}")
    public Book getOneBook(@PathVariable Long id) {
        Optional<Book> book = repository.findById(id);
        return book.orElse(null); // ou gestion erreur plus tard
    }

    // GET /books/count → renvoie nb de lignes (JdbcTemplate)
    @GetMapping("/count")
    public Integer getCountBooks() {
        return jdbcTemplate.queryForObject("SELECT COUNT(*) FROM books", Integer.class);
    }

    //POST /books pour ajouter un livre
    @PostMapping
    public ResponseEntity<Book> addBook(@RequestBody Book book) {
        // On sauvegarde (id sera auto-généré si la table est configurée)
        Book saved = repository.save(book);

        // Construire l'URI vers la ressource créée : /books/one/{id}
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()            // /books
                .path("/one/{id}")              // /books/one/{id}
                .buildAndExpand(saved.getId())
                .toUri();

        return ResponseEntity.created(location).body(saved);
    }
}
