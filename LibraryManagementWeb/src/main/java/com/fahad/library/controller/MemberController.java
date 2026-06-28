package com.fahad.library.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.fahad.library.model.Member;
import com.fahad.library.repository.MemberRepository;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;

@Controller
public class MemberController {

    @Autowired
    private MemberRepository memberRepository;

    @GetMapping("/members")
    public String viewMembers(Model model) {

        model.addAttribute("members",
                memberRepository.findAll());

        return "members";
    }

    @GetMapping("/members/new")
    public String showAddMemberForm(Model model) {

        model.addAttribute("member", new Member());

        return "add-member";
    }

    @PostMapping("/members/save")
    public String saveMember(@Valid @ModelAttribute("member") Member member,
                             BindingResult result) {

        if (result.hasErrors()) {
            return "add-member";
        }

        memberRepository.save(member);

        return "redirect:/members";
    }
    @GetMapping("/members/edit/{id}")
    public String showEditMemberForm(@PathVariable int id,
                                     Model model) {

        Member member =
                memberRepository.findById(id).orElse(null);

        model.addAttribute("member", member);

        return "edit-member";
    }

    @PostMapping("/members/update")
    public String updateMember(@Valid @ModelAttribute("member") Member member,
                               BindingResult result) {

        if (result.hasErrors()) {
            return "edit-member";
        }

        memberRepository.save(member);

        return "redirect:/members";
    }
    @GetMapping("/members/delete/{id}")
    public String deleteMember(@PathVariable int id) {

        memberRepository.deleteById(id);

        return "redirect:/members";
    }
    
    @GetMapping("/members/search")
    public String searchMembers(@RequestParam String keyword,
                                Model model) {

        model.addAttribute("members",
                memberRepository.findByNameContainingIgnoreCase(keyword));

        return "members";
    }
}