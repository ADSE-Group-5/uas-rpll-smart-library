package com.smartlibrary.ai;

import com.smartlibrary.entity.Book;
import com.smartlibrary.entity.Loan;
import com.smartlibrary.repository.BookRepository;
import com.smartlibrary.repository.LoanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class LibraryTools {

    private final BookRepository bookRepository;
    private final LoanRepository loanRepository;

    @Tool(description = "Cek ketersediaan buku di perpustakaan berdasarkan judul buku. " +
            "Mengembalikan informasi apakah buku tersedia dan berapa salinan yang tersisa.")
    public String checkBookAvailability(
            @ToolParam(description = "Judul buku yang ingin dicek ketersediaannya") String title) {

        List<Book> books = bookRepository.findByTitleContainingIgnoreCase(title);

        if (books.isEmpty()) {
            return "Tidak ditemukan buku dengan judul yang mengandung '" + title + "'.";
        }

        StringBuilder result = new StringBuilder();
        for (Book book : books) {
            result.append(String.format(
                    "Judul: %s | Penulis: %s | ISBN: %s | Tersedia: %d dari %d eksemplar | Status: %s%n",
                    book.getTitle(),
                    book.getAuthor(),
                    book.getIsbn(),
                    book.getAvailableCopies(),
                    book.getTotalCopies(),
                    book.isAvailable() ? "TERSEDIA" : "TIDAK TERSEDIA"
            ));
        }
        return result.toString();
    }

    @Tool(description = "Cek status peminjaman aktif seorang anggota perpustakaan berdasarkan ID anggota. " +
            "Mengembalikan daftar buku yang sedang dipinjam beserta tanggal jatuh tempo.")
    public String checkMemberLoanStatus(
            @ToolParam(description = "ID anggota perpustakaan, contoh: MBR001") String memberId) {

        List<Loan> activeLoans = loanRepository.findActiveLoansByMemberId(memberId);

        if (activeLoans.isEmpty()) {
            return "Anggota dengan ID " + memberId + " tidak memiliki peminjaman aktif.";
        }

        StringBuilder result = new StringBuilder();
        result.append("Peminjaman aktif anggota ").append(memberId).append(":\n");
        for (Loan loan : activeLoans) {
            result.append(String.format(
                    "- Buku: %s | Tanggal Pinjam: %s | Jatuh Tempo: %s | Status: %s%n",
                    loan.getBook().getTitle(),
                    loan.getLoanDate(),
                    loan.getDueDate(),
                    loan.getStatus()
            ));
        }
        result.append("Total peminjaman aktif: ").append(activeLoans.size()).append(" buku.");
        return result.toString();
    }

    @Tool(description = "Cari buku berdasarkan kata kunci di judul, penulis, atau sinopsis.")
    public String searchBooks(
            @ToolParam(description = "Kata kunci pencarian buku") String keyword) {

        List<Book> books = bookRepository.searchByKeyword(keyword);

        if (books.isEmpty()) {
            return "Tidak ditemukan buku dengan kata kunci '" + keyword + "'.";
        }

        return books.stream()
                .map(book -> String.format(
                        "Judul: %s | Penulis: %s | Kategori: %s | Tersedia: %d eksemplar",
                        book.getTitle(),
                        book.getAuthor(),
                        book.getCategory().getName(),
                        book.getAvailableCopies()
                ))
                .collect(Collectors.joining("\n"));
    }
}
