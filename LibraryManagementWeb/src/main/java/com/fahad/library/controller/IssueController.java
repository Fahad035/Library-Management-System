package com.fahad.library.controller;

import java.time.LocalDate;
import com.fahad.library.model.Book;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.fahad.library.model.Issue;
import com.fahad.library.repository.BookRepository;
import com.fahad.library.repository.IssueRepository;
import com.fahad.library.repository.MemberRepository;

@Controller
public class IssueController {

    @Autowired
    private IssueRepository issueRepository;

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private MemberRepository memberRepository;

    @GetMapping("/issues")
    public String viewIssues(Model model) {

        model.addAttribute("issues",
                issueRepository.findAll());

        return "issues";
    }

    @GetMapping("/issues/new")
    public String showIssueForm(Model model) {

        model.addAttribute("issue", new Issue());

        model.addAttribute("books",
                bookRepository.findAll());

        model.addAttribute("members",
                memberRepository.findAll());

        return "add-issue";
    }

    @PostMapping("/issues/save")
    public String saveIssue(@ModelAttribute Issue issue, Model model) {

        Book book = bookRepository.findById(issue.getBook().getBookId())
                .orElse(null);

        if (book != null && book.getQuantity() > 0) {

            book.setQuantity(book.getQuantity() - 1);
            bookRepository.save(book);

            issue.setBook(book);
            issue.setIssueDate(LocalDate.now());
            issue.setReturned(false);

            issueRepository.save(issue);

            return "redirect:/issues";
        }

        model.addAttribute("error", "Book is out of stock!");
        model.addAttribute("issue", new Issue());
        model.addAttribute("books", bookRepository.findAll());
        model.addAttribute("members", memberRepository.findAll());

        return "add-issue";
    }
    
    @GetMapping("/issues/return/{id}")
    public String returnBook(@PathVariable int id) {

        Issue issue = issueRepository.findById(id).orElse(null);

        if (issue != null && !issue.isReturned()) {

            issue.setReturned(true);
            issue.setReturnDate(LocalDate.now());

            Book book = issue.getBook();
            book.setQuantity(book.getQuantity() + 1);

            bookRepository.save(book);
            issueRepository.save(issue);
        }

        return "redirect:/issues";
    }}