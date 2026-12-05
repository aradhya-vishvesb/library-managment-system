package com.library.repo;

import com.library.model.Loan;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoanRepository extends JpaRepository<Loan, Long> {
    List<Loan> findAllByOrderByIssueDateDescIdDesc();
    long countByReturnDateIsNull();
    boolean existsByBookIdAndReturnDateIsNull(Long bookId);
    boolean existsByMemberIdAndReturnDateIsNull(Long memberId);
}
