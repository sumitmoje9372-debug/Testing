package com.vodafone.book.DtoPackage;

import lombok.Data;

@Data
public class Check {
    String bookName;
    String bookAuthor;
    String msg="book is available for rent";
}
