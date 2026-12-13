package com.example.BusBooking.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.example.BusBooking.Entity.Book;
import com.example.BusBooking.Service.BookService;
import java.util.List;
import org.springframework.web.bind.annotation.RequestMapping;


@RequestMapping("/book")
@RestController 
public class BookController {
    @Autowired 
    BookService bookService;

    @PostMapping("/insert")
    public Book insert(@RequestBody Book book) {
        return bookService.insert(book);
    }

    @PostMapping("/insertAll")
    public List<Book> insertAll(@RequestBody List<Book> book) {
        return bookService.insertAll(book);
    }

    @GetMapping ("/getAll")
    public List<Book> getAll() {
        return bookService.getAll();
    }

    @GetMapping ("/getById/{id}")
    public Book getById(@PathVariable int id) {
        return bookService.getById(id);
    }

    @PutMapping ("/update/{id}")
    public String update(@PathVariable int id, @RequestBody Book book) {
        return bookService.update(id, book);
    }

    @DeleteMapping ("/delete/{id}")
    public String delete(@PathVariable int id) {
        return bookService.delete(id);
    }

    
}

    
    

