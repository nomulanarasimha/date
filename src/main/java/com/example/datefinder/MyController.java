package com.example.datefinder;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
@RestController
public class MyController {
    @GetMapping("/100+days")
    public String getDateOf100DateAfter() {
        LocalDate obj=LocalDate.now().plusDays(100);
        
        DateTimeFormatter f=DateTimeFormatter.ofPattern("dd-MM-yyyy");
        String fi=obj.format(f);


        return fi;
    }

}
