package com.vodafone.book.DtoPackage;

import jakarta.validation.constraints.*;
import lombok.Data;
import org.springframework.stereotype.Component;

@Component

public class BooksAdd {
    @NotBlank(message = "name cannot be blank plzz provide")
   private String bookName;
    @NotEmpty(message = "book author is compulsory")
    private String bookAuthor;
    private String succed="added succesfully";

    public String getBookName() {
        return bookName;
    }
    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public String getBookAuthor() {
        return bookAuthor;
    }

    public void setBookAuthor(String bookAuthor) {
        this.bookAuthor = bookAuthor;
    }

    public String getSucced() {
        return succed;
    }

    public void setSucced(String succed) {
        this.succed = succed;
    }


}
