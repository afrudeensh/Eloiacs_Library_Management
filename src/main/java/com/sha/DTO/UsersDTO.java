package com.sha.DTO;

import com.sha.enums.Gender;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class UsersDTO {
    private Long id;
    private String name;
    private String email;
    private LocalDate dob;
    private String address;
    private Gender gender;
    private LocalDateTime createdAt;

    private List<BooksDTO> borrowedBooks; // Optional: list of books borrowed by the user

    public UsersDTO(Long id, String name, String email, LocalDate dob, String address, Gender gender, LocalDateTime createdAt, List<BooksDTO> borrowedBooks) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.dob = dob;
        this.address = address;
        this.gender = gender;
        this.createdAt = createdAt;
        this.borrowedBooks = borrowedBooks;
    }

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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getDob() {
        return dob;
    }

    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public List<BooksDTO> getBorrowedBooks() {
        return borrowedBooks;
    }

    public void setBorrowedBooks(List<BooksDTO> borrowedBooks) {
        this.borrowedBooks = borrowedBooks;
    }
}
