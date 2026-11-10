package com.smartlibrary.service;

import com.smartlibrary.entity.Book;
import com.smartlibrary.entity.Loan;
import com.smartlibrary.entity.Member;
import com.smartlibrary.repository.BookRepository;
import com.smartlibrary.repository.LoanRepository;
import com.smartlibrary.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class LoanService {

    private final LoanRepository loanRepository;
    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;

    public List<Loan> findAll() {
        return loanRepository.findAll();
    }

    public Optional<Loan> findById(Long id) {
        return loanRepository.findById(id);
    }

    public List<Loan> findActiveLoansByMemberId(String memberId) {
        return loanRepository.findActiveLoansByMemberId(memberId);
    }

    public long countActiveLoansByMemberId(String memberId) {
        return loanRepository.countActiveLoansByMemberId(memberId);
    }

    public Loan createLoan(String memberId, Long bookId) {
        Member member = memberRepository.findByMemberId(memberId)
                .orElseThrow(() -> new RuntimeException("Anggota dengan ID " + memberId + " tidak ditemukan"));

        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Buku dengan ID " + bookId + " tidak ditemukan"));

        if (!book.isAvailable()) {
            throw new RuntimeException("Buku '" + book.getTitle() + "' sedang tidak tersedia");
        }

        long activeLoans = loanRepository.countActiveLoansByMemberId(memberId);
        if (activeLoans >= 3) {
            throw new RuntimeException("Anggota sudah mencapai batas maksimal peminjaman (3 buku)");
        }

        book.setAvailableCopies(book.getAvailableCopies() - 1);
        bookRepository.save(book);

        Loan loan = Loan.builder()
                .book(book)
                .member(member)
                .loanDate(LocalDate.now())
                .dueDate(LocalDate.now().plusDays(14))
                .status(Loan.LoanStatus.ACTIVE)
                .build();

        return loanRepository.save(loan);
    }

    public Loan returnBook(Long loanId) {
        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new RuntimeException("Peminjaman dengan ID " + loanId + " tidak ditemukan"));

        loan.setReturnDate(LocalDate.now());
        loan.setStatus(Loan.LoanStatus.RETURNED);

        Book book = loan.getBook();
        book.setAvailableCopies(book.getAvailableCopies() + 1);
        bookRepository.save(book);

        return loanRepository.save(loan);
    }
}
