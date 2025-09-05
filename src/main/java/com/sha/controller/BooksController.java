package com.sha.controller;

import com.sha.DTO.BooksDTO;
import com.sha.DTO.UsersDTO;
import com.sha.entity.Books;
import com.sha.entity.Users;
import com.sha.repository.BooksRepository;
import com.sha.repository.UsersRepository;
import com.sha.serviceImpl.BooksServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/books")
public class BooksController {

    @Autowired
    private BooksServiceImpl booksService;

    @Autowired
    private UsersRepository usersRepository;

    @Autowired
    private BooksRepository booksRepository;

    @GetMapping
    public List<Books> getAllBooks() {
        return booksService.getAllBooks();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Books> getById(@PathVariable Long id) {
        Books books = booksService.getById(id);
        return ResponseEntity.ok(books);
    }

    @PostMapping("/save")
    public ResponseEntity<Books> createBook(@RequestBody BooksDTO booksDTO) {
        Books savedBook = booksService.create(booksDTO);
        return ResponseEntity.ok(savedBook);
    }

    @PutMapping("/{id}")
    public Books update(@RequestBody BooksDTO booksDTO, @PathVariable Long id) {
        return booksService.update(booksDTO, id);
    }

    @GetMapping("/search")
    public List<Books> searchBooks(
            @RequestParam(value = "title", required = false) String title,
            @RequestParam(value = "author", required = false) String author) {

        if (title != null && !title.isEmpty() && author != null && !author.isEmpty()) {
            // Search where BOTH title AND author match
            return booksService.searchByTitleAndAuthor(title, author);
        } else if (title != null && !title.isEmpty()) {
            return booksService.searchByTitle(title);
        } else if (author != null && !author.isEmpty()) {
            return booksService.searchByAuthor(author);
        } else {
            return List.of(); // return empty list if no params
        }
    }

    @PostMapping("/borrow/{bookId}")
    public ResponseEntity<Books> borrowBook(@PathVariable Long bookId, @RequestParam Long userId) {
        Books book = booksService.getById(bookId);

        if (book.getAvailableCopies() <= 0) {
            return ResponseEntity.badRequest().body(null); // No copies available
        }

        Users user = usersRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));

        book.setUsers(user); // assign book to user
        book.setAvailableCopies(book.getAvailableCopies() - 1); // decrement availability

        Books updatedBook = booksRepository.save(book);
        return ResponseEntity.ok(updatedBook);
    }


}
