package com.book.session6.controller;

import com.book.session6.model.Book;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
public class BookController {
    private List<Book> books = new ArrayList<>();

    public BookController() {
        books.add(new Book(1, "Java Core", "Nguyen Van A", 250000));
        books.add(new Book(2, "Spring MVC", "Tran Van B", 320000));
        books.add(new Book(3, "Python Basic", "Le Van C", 150000));
        books.add(new Book(4, "Data Structure", "Pham Van D", 400000));
    }

    @GetMapping("/books")
    public String listBooks(Model model) {
        model.addAttribute("books", books);
        return "books";
    }

    @GetMapping("/books/{id}")
    public String bookDetail(@PathVariable int id, Model model) {
        for (Book b : books) {
            if (b.getId() == id) {
                model.addAttribute("book", b);
                return "book-detail";
            }
        }
        return "redirect:/books";
    }
}