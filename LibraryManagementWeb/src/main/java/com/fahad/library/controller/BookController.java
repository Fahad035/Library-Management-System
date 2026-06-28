package com.fahad.library.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;

import com.fahad.library.model.Book;
import com.fahad.library.repository.BookRepository;
@Controller
public class BookController {

    @Autowired
    private BookRepository bookRepository;

    @GetMapping("/books")
    public String viewBooks(Model model) {

        model.addAttribute("books", bookRepository.findAll());

        return "books";
    }
    
    @GetMapping("/books/new")
    public String showAddBookForm(Model model) {

        model.addAttribute("book", new Book());

        return "add-book";
    }

    @PostMapping("/books/save")
    public String saveBook(@Valid @ModelAttribute("book") Book book,
                           BindingResult result) {

        if (result.hasErrors()) {
            return "add-book";
        }

        bookRepository.save(book);

        return "redirect:/books";
    }    
    @GetMapping("/books/delete/{id}")
    public String deleteBook(@PathVariable int id) {

        bookRepository.deleteById(id);

        return "redirect:/books";
    }  
    
    @GetMapping("/books/edit/{id}")
    public String showEditForm(@PathVariable int id, Model model) {

        Book book = bookRepository.findById(id).orElse(null);

        model.addAttribute("book", book);

        return "edit-book";
    }
    @PostMapping("/books/update")
    public String updateBook(@Valid @ModelAttribute("book") Book book,
                             BindingResult result) {

        if (result.hasErrors()) {
            return "edit-book";
        }

        bookRepository.save(book);

        return "redirect:/books";
    }    
    @GetMapping("/books/search")
    public String searchBooks(@RequestParam String keyword,
                              Model model) {

        model.addAttribute("books",
                bookRepository.findByTitleContainingIgnoreCase(keyword));

        return "books";
    }
}