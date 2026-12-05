package com.library.controller;

import com.library.model.*;
import com.library.repo.*;
import com.library.service.LibraryService;
import java.util.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/** REST API used by the React screen (/react/index.html). */
@RestController
@RequestMapping("/api")
public class ApiController {
    private final BookRepository books;
    private final MemberRepository members;
    private final LoanRepository loans;
    private final LibraryService service;

    public ApiController(BookRepository books, MemberRepository members, LoanRepository loans, LibraryService service) {
        this.books = books; this.members = members; this.loans = loans; this.service = service;
    }

    @GetMapping("/stats")
    public Map<String, Long> stats() {
        return Map.of("books", books.count(), "members", members.count(),
            "issued", loans.countByReturnDateIsNull(),
            "overdue", loans.findAll().stream().filter(Loan::isOverdue).count());
    }

    @GetMapping("/books") public List<Book> books() { return books.findAll(); }
    @PostMapping("/books") public Book addBook(@RequestBody Book b) {
        b.setId(null); b.setTotalCopies(Math.max(1, b.getTotalCopies())); b.setAvailableCopies(b.getTotalCopies());
        if (b.getCategory() == null || b.getCategory().isBlank()) b.setCategory("General");
        return books.save(b);
    }
    @GetMapping("/members") public List<Member> members() { return members.findAll(); }
    @GetMapping("/loans") public List<Loan> loans() { return loans.findAllByOrderByIssueDateDescIdDesc(); }

    @PostMapping("/loans")
    public ResponseEntity<?> issue(@RequestBody Map<String, Long> body) {
        try { service.issue(body.get("bookId"), body.get("memberId")); return ResponseEntity.ok(Map.of("ok", true)); }
        catch (RuntimeException e) { return ResponseEntity.badRequest().body(Map.of("error", e.getMessage())); }
    }
    @PostMapping("/loans/{id}/return")
    public Map<String, Boolean> returnBook(@PathVariable Long id) { service.returnBook(id); return Map.of("ok", true); }
}
