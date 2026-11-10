package com.smartlibrary.repository;

import com.smartlibrary.entity.Loan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LoanRepository extends JpaRepository<Loan, Long> {

    List<Loan> findByMemberId(Long memberId);

    List<Loan> findByBookId(Long bookId);

    @Query("SELECT l FROM Loan l WHERE l.member.memberId = :memberId AND l.status = 'ACTIVE'")
    List<Loan> findActiveLoansByMemberId(@Param("memberId") String memberId);

    @Query("SELECT l FROM Loan l WHERE l.book.id = :bookId AND l.status = 'ACTIVE'")
    List<Loan> findActiveLoansByBookId(@Param("bookId") Long bookId);

    @Query("SELECT COUNT(l) FROM Loan l WHERE l.member.memberId = :memberId AND l.status = 'ACTIVE'")
    long countActiveLoansByMemberId(@Param("memberId") String memberId);
}
