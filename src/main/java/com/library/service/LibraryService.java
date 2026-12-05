package com.library.service;

import com.library.model.*;
import com.library.repo.*;
import java.time.LocalDate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class LibraryService {
    public static final int LOAN_DAYS = 14;
    private final BookRepository books;
    private final MemberRepository members;
    private final LoanRepository loans;

    public LibraryService(BookRepository books, MemberRepository members, LoanRepository loans) {
        this.books = books; this.members = members; this.loans = loans;
    }

    @Transactional
    public void issue(Long bookId, Long memberId) {
        Book book = books.findById(bookId).orElseThrow(() -> new IllegalArgumentException("Book not found"));
        Member member = members.findById(memberId).orElseThrow(() -> new IllegalArgumentException("Member not found"));
        if (book.getAvailableCopies() <= 0) throw new IllegalStateException("No copies available");
        book.setAvailableCopies(book.getAvailableCopies() - 1);
        Loan loan = new Loan();
        loan.setBook(book); loan.setMember(member);
        loan.setIssueDate(LocalDate.now()); loan.setDueDate(LocalDate.now().plusDays(LOAN_DAYS));
        loans.save(loan);
    }

    @Transactional
    public void returnBook(Long loanId) {
        Loan loan = loans.findById(loanId).orElseThrow(() -> new IllegalArgumentException("Loan not found"));
        if (loan.isReturned()) return;
        loan.setReturnDate(LocalDate.now());
        Book b = loan.getBook();
        b.setAvailableCopies(b.getAvailableCopies() + 1);
    }
}
