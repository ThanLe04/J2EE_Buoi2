package com.example.demo.controller;

import com.example.demo.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @Autowired
    private BookService bookService;

    // Truy cập qua /home hoặc /api/books để xem giao diện index.html
    @GetMapping({"/home"})
    public String showIndexPage(Model model) {
        // Gửi danh sách sách sang giao diện Thymeleaf
        model.addAttribute("books", bookService.getAllBooks());
        
        // Trả về tên file html (không cần đuôi .html)
        return "index"; 
    }
}