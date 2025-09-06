package com.library.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.library.repository.BookRepository;
@Service
public class BookService {
    private BookRepository bookRepository;
    @Autowired
    public BookService(BookRepository bookRepository) {
    	this.bookRepository = bookRepository;
    	System.out.println("[INFO] Constructor injection used.");
    	
    }
    @Autowired
    public void setBookRepository(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
        System.out.println("[INFO] Constructor injection used.");
    }

    public void addBook() {
        System.out.println("BookService: Adding book...");
        bookRepository.save();
    }
}

