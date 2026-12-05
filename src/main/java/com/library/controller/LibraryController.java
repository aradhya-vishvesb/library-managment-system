package com.library.controller;

import com.library.model.*;
import com.library.repo.*;
import com.library.service.LibraryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class LibraryController {
    private final BookRepository books;
    private final MemberRepository members;
    private final LoanRepository loans;
    private final LibraryService service;

    public LibraryController(BookRepository books, MemberRepository members, LoanRepository loans, LibraryService service) {
        this.books = books; this.members = members; this.loans = loans; this.service = service;
    }

    @GetMapping("/")
    public String dashboard(Model m) {
        var all = loans.findAll();
        m.addAttribute("bookCount", books.count());
        m.addAttribute("memberCount", members.count());
        m.addAttribute("issuedCount", loans.countByReturnDateIsNull());
        m.addAttribute("overdueCount", all.stream().filter(Loan::isOverdue).count());
        m.addAttribute("recent", loans.findAllByOrderByIssueDateDescIdDesc().stream().limit(5).toList());
        return "dashboard";
    }

    // ---------- Books ----------
    @GetMapping("/books")
    public String books(@RequestParam(defaultValue = "") String q, Model m) {
        m.addAttribute("books", q.isBlank() ? books.findAll()
            : books.findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCaseOrIsbnContainingIgnoreCase(q, q, q));
        m.addAttribute("q", q);
        return "books";
    }

    @PostMapping("/books")
    public String addBook(@RequestParam String title, @RequestParam String author, @RequestParam(required = false) String isbn,
                          @RequestParam(defaultValue = "General") String category, @RequestParam(defaultValue = "1") int copies,
                          RedirectAttributes ra) {
        books.save(new Book(title, author, isbn, category.isBlank() ? "General" : category, Math.max(1, copies)));
        ra.addFlashAttribute("msg", "Book added");
        return "redirect:/books";
    }

    @PostMapping("/books/{id}/delete")
    public String deleteBook(@PathVariable Long id, RedirectAttributes ra) {
        if (loans.existsByBookIdAndReturnDateIsNull(id)) ra.addFlashAttribute("err", "This book is still issued to someone");
        else { books.deleteById(id); ra.addFlashAttribute("msg", "Book removed"); }
        return "redirect:/books";
    }

    // ---------- Members ----------
    @GetMapping("/members")
    public String members(Model m) { m.addAttribute("members", members.findAll()); return "members"; }

    @PostMapping("/members")
    public String addMember(@RequestParam String name, @RequestParam(required = false) String email,
                            @RequestParam(required = false) String phone, RedirectAttributes ra) {
        members.save(new Member(name, email, phone));
        ra.addFlashAttribute("msg", "Member added");
        return "redirect:/members";
    }

    @PostMapping("/members/{id}/delete")
    public String deleteMember(@PathVariable Long id, RedirectAttributes ra) {
        if (loans.existsByMemberIdAndReturnDateIsNull(id)) ra.addFlashAttribute("err", "This member still has books to return");
        else { members.deleteById(id); ra.addFlashAttribute("msg", "Member removed"); }
        return "redirect:/members";
    }

    // ---------- Loans ----------
    @GetMapping("/loans")
    public String loans(Model m) {
        m.addAttribute("loans", loans.findAllByOrderByIssueDateDescIdDesc());
        m.addAttribute("books", books.findByAvailableCopiesGreaterThan(0));
        m.addAttribute("members", members.findAll());
        return "loans";
    }

    @PostMapping("/loans")
    public String issue(@RequestParam Long bookId, @RequestParam Long memberId, RedirectAttributes ra) {
        try { service.issue(bookId, memberId); ra.addFlashAttribute("msg", "Book issued for " + LibraryService.LOAN_DAYS + " days"); }
        catch (RuntimeException e) { ra.addFlashAttribute("err", e.getMessage()); }
        return "redirect:/loans";
    }

    @PostMapping("/loans/{id}/return")
    public String returnBook(@PathVariable Long id, RedirectAttributes ra) {
        service.returnBook(id);
        ra.addFlashAttribute("msg", "Book returned");
        return "redirect:/loans";
    }
}
