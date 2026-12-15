package com.vodafone.book.DtoPackage;

import lombok.Data;
import org.springframework.stereotype.Component;

@Component
@Data
public class RentBook {
    String StudentName;
    String BookName;
    String BookAuthor;
    String BuyDays;
    String ReturnDay;
}
