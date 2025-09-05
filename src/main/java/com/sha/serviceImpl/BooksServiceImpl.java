package com.sha.serviceImpl;

import com.sha.DTO.BooksDTO;
import com.sha.entity.Books;
import com.sha.entity.Users;
import com.sha.repository.BooksRepository;
import com.sha.repository.UsersRepository;
import com.sha.service.BooksService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Service
public class BooksServiceImpl implements BooksService {

    @Autowired
    private BooksRepository booksRepository;

    @Autowired
    private UsersRepository usersRepository;

    public List<Books> getAllBooks() {
        return booksRepository.findAll();
    }

    public Books getById(Long id) {
        return booksRepository.findById(id).orElseThrow(() -> new RuntimeException("Book not found with Id " + id));
    }

    @Override
    public Books create(BooksDTO booksDTO) {
        Books books = new Books();
        books.setBookTitle(booksDTO.getBookTitle());
        books.setAuthor(booksDTO.getAuthor());
        books.setIsbn(booksDTO.getIsbn());
        books.setTotalCopies(booksDTO.getTotalCopies());
        books.setAvailableCopies(booksDTO.getAvailableCopies());
        books.setPublishedYear(booksDTO.getPublishedYear());

        // Set the user if userId is provided (borrow book)
        if (booksDTO.getUserId() != null) {
            Users user = usersRepository.findById(booksDTO.getUserId()).orElseThrow(() -> new RuntimeException("User not found with id: " + booksDTO.getUserId()));

            books.setUsers(user);

            // If user is borrowing, decrement available copies
            if (books.getAvailableCopies() > 0) {
                books.setAvailableCopies(books.getAvailableCopies() - 1);
            } else {
                throw new RuntimeException("No copies available to borrow.");
            }
        } else {
            books.setUsers(null); // book is not borrowed yet
        }

        return booksRepository.save(books);
    }


    @Override
    public Books update(BooksDTO booksDTO, Long id) {
        Books existingBook = booksRepository.findById(id).orElseThrow(() -> new RuntimeException("Book not found with Id " + id));

        // Update fields from DTO
        existingBook.setBookTitle(booksDTO.getBookTitle());
        existingBook.setAuthor(booksDTO.getAuthor());
        existingBook.setIsbn(booksDTO.getIsbn());
        existingBook.setTotalCopies(booksDTO.getTotalCopies());
        existingBook.setPublishedYear(booksDTO.getPublishedYear());

        // Set availableCopies carefully
        int borrowedCount = existingBook.getTotalCopies() - existingBook.getAvailableCopies();

        // Update availableCopies based on new totalCopies
        int newAvailable = booksDTO.getTotalCopies() - borrowedCount;
        if (newAvailable < 0) {
            throw new RuntimeException("Cannot reduce total copies below borrowed count.");
        }
        existingBook.setAvailableCopies(newAvailable);

        // Update the user if userId is provided (borrow book)
        if (booksDTO.getUserId() != null) {
            Users user = usersRepository.findById(booksDTO.getUserId())
                    .orElseThrow(() -> new RuntimeException("User not found with id: " + booksDTO.getUserId()));
            existingBook.setUsers(user);

            // Automatically reduce available copies
            if (existingBook.getAvailableCopies() > 0) {
                existingBook.setAvailableCopies(existingBook.getAvailableCopies() - 1);
            }
        } else {
            existingBook.setUsers(null);
        }

        return booksRepository.save(existingBook);
    }


    @Override
    public void delete(Long id) {

    }

    // Search books by title only
    public List<Books> searchByTitle(String title) {
        return booksRepository.findByBookTitleContainingIgnoreCase(title);
    }

    // Search books by author only
    public List<Books> searchByAuthor(String author) {
        return booksRepository.findByAuthorContainingIgnoreCase(author);
    }

    // Search by either title or author
    public List<Books> searchByTitleAndAuthor(String title, String author) {
        return booksRepository.findByBookTitleContainingIgnoreCaseAndAuthorContainingIgnoreCase(title, author);
    }


}
