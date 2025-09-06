package com.example.Library.Service;

import com.example.Library.Entity.Book;
import com.example.Library.Repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {
    @Autowired
    private BookRepository bookrepo;

    public List<Book> getbook(){
        return bookrepo.findAll();
    }

    public  Book addbook(Book book){
        return bookrepo.save(book);
    }

    public void deleteBook(int Bookid){
         bookrepo.deleteById(Bookid);
    }

    public Book updateBook(int id, Book updatedBook) {
        return bookrepo.findById(id)
                .map(existingBook -> {
                    existingBook.setBook(updatedBook.getBook());
                    existingBook.setAuthor(updatedBook.getAuthor());
                    return bookrepo.save(existingBook);
                })
                .orElse(null);
}}
