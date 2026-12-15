package com.vodafone.book.BookServicePackage;

import com.vodafone.book.Book;
import com.vodafone.book.BookRepoPackage.BookRepo;
import com.vodafone.book.DtoPackage.BooksAdd;
import com.vodafone.book.DtoPackage.Check;
import com.vodafone.book.DtoPackage.ReturnDetails;
import com.vodafone.book.ExceptionPackage.DataNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookSr {
    BookRepo repo;
    BookSr(BookRepo repo){
        this.repo=repo;
    }
    public BooksAdd addBook(BooksAdd book){
                    Book book1=MapToBook(book);
                    Book book2=repo.save(book1);
                    return MapToBooksAdd(book2);
    }
    public Check getBookSr(Integer id){
               return null;
    }
    public Page<Book> getAllSR(Pageable pageable){
       return repo.findAll(pageable);
    }

    public Book MapToBook(BooksAdd book){
         Book book1=new Book();
         book1.setBookName(book.getBookName());
         book1.setBookAuthor(book.getBookAuthor());



         return book1;
    }
    public BooksAdd MapToBooksAdd(Book book){
        BooksAdd booksAdd=new BooksAdd();
        booksAdd.setBookAuthor(book.getBookAuthor());
        booksAdd.setBookName(book.getBookName());
        booksAdd.getSucced();
        return booksAdd;
    }
    public Check MapToCheckingBook(Book book){
      Check check=new Check();
      check.setBookAuthor(book.getBookAuthor());
        check.setBookName(book.getBookName());
        check.getMsg();
        return check;
    }
    public List<Check> MapToListCheck(List<Book> books){
        List<Check> list=new ArrayList<>();
        for(Book book: books){
            Check check=new Check();
            check.setBookName(book.getBookName());
            check.setBookAuthor(book.getBookAuthor());
            check.getMsg();
            list.add(check);
        }
        return list;
    }
}
