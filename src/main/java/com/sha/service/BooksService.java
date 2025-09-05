package com.sha.service;

import com.sha.DTO.BooksDTO;
import com.sha.entity.Books;



public interface BooksService {
    Books create(BooksDTO booksDTO);
    Books update(BooksDTO booksDTO, Long id);
    void delete(Long id);
}
