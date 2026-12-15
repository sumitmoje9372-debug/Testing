package com.vodafone.book.ExceptionPackage;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Map;

@Data
@AllArgsConstructor
public class ValidationClass {
    private LocalDateTime localDateTime;
    private StringBuffer path;
  private Integer statuscode;
    private String msg;
    private Map<String,String> map;

}
