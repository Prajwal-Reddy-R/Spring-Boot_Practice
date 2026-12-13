package com.example.BusBooking.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.BusBooking.Entity.Book;
import com.example.BusBooking.Repo.BookRepo;

@Service
public class BookService {

    @Autowired
    BookRepo bookRepo;

    public Book insert(Book book) {
        return bookRepo.save(book);
    }

    public List<Book> insertAll(List<Book> books) {
        return bookRepo.saveAll(books);
    }

    public List<Book> getAll() {
        return bookRepo.findAll();
    }

    public Book getById(int id) {
        return bookRepo.findById(id).orElse(null);
    }

    public String update(int id, Book book) {
        if (!bookRepo.existsById(id)) {
            return "Booking not found";
        }

        book.setBookId(id);
        bookRepo.save(book);

        return "Booking updated successfully";
    }

    public String delete(int id) {
        if (!bookRepo.existsById(id)) {
            return "Booking not found";
        }

        bookRepo.deleteById(id);

        return "Booking deleted successfully";
    }
}