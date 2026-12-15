package com.vodafone.book.BookController;

import com.vodafone.book.Book;
import com.vodafone.book.BookServicePackage.BookSr;
import com.vodafone.book.DtoPackage.BooksAdd;
import com.vodafone.book.DtoPackage.Check;
import com.vodafone.book.DtoPackage.ReturnDetails;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/library")
public class BookCR {
    BookSr sr;
    BookCR(BookSr sr){
        this.sr=sr;
    }
    @PostMapping
    public ResponseEntity<BooksAdd> addBookCR(@Valid @RequestBody BooksAdd book){

        BooksAdd BK =sr.addBook(book);
        return ResponseEntity.status(HttpStatus.CREATED).body(BK);
    }
@GetMapping("/get/{id}")
    public ResponseEntity<Check> getBookCR(@PathVariable Integer id){
                                  Check check   =sr.getBookSr(id);
                                  return ResponseEntity.status(HttpStatus.FOUND).body(check);
    }
@GetMapping
    public Page<Book> getAllCR(Pageable pageable){

    return sr.getAllSR(pageable);
    }
}
