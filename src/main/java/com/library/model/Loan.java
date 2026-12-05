package com.library.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Loan {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional = false) private Book book;
    @ManyToOne(optional = false) private Member member;
    private LocalDate issueDate;
    private LocalDate dueDate;
    private LocalDate returnDate;

    public boolean isReturned() { return returnDate != null; }
    public boolean isOverdue() { return returnDate == null && dueDate.isBefore(LocalDate.now()); }
    /** Fine of Rs 5 per day late. */
    public long getFine() {
        LocalDate end = returnDate != null ? returnDate : LocalDate.now();
        long days = java.time.temporal.ChronoUnit.DAYS.between(dueDate, end);
        return days > 0 ? days * 5 : 0;
    }
    public Long getId() { return id; }
    public Book getBook() { return book; }
    public void setBook(Book book) { this.book = book; }
    public Member getMember() { return member; }
    public void setMember(Member member) { this.member = member; }
    public LocalDate getIssueDate() { return issueDate; }
    public void setIssueDate(LocalDate d) { this.issueDate = d; }
    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate d) { this.dueDate = d; }
    public LocalDate getReturnDate() { return returnDate; }
    public void setReturnDate(LocalDate d) { this.returnDate = d; }
}
