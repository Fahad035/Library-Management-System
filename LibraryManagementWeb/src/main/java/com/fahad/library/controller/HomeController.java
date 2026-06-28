package com.fahad.library.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.fahad.library.repository.BookRepository;
import com.fahad.library.repository.MemberRepository;
import com.fahad.library.repository.IssueRepository;

@Controller
public class HomeController {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private MemberRepository memberRepository;

    @Autowired
    private IssueRepository issueRepository;

    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute("bookCount",
                bookRepository.count());

        model.addAttribute("memberCount",
                memberRepository.count());

        model.addAttribute("issueCount",
                issueRepository.count());

        return "index";
    }
}