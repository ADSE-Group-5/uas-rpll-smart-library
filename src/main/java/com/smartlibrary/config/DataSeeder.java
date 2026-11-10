package com.smartlibrary.config;

import com.smartlibrary.ai.BookEmbeddingService;
import com.smartlibrary.ai.RagService;
import com.smartlibrary.entity.*;
import com.smartlibrary.repository.*;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataSeeder.class);

    private final CategoryRepository categoryRepository;
    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;
    private final LoanRepository loanRepository;
    private final BookEmbeddingService bookEmbeddingService;
    private final RagService ragService;

    @Override
    @Transactional
    public void run(String... args) {
        if (bookRepository.count() > 0) {
            log.info("Data sudah ada, melewati proses seeding.");
            return;
        }

        log.info("Memulai seeding data awal...");

        // Kategori
        Category fiksi = categoryRepository.save(Category.builder()
                .name("Fiksi").description("Buku-buku fiksi dan novel").build());
        Category sains = categoryRepository.save(Category.builder()
                .name("Sains & Teknologi").description("Buku-buku ilmu pengetahuan dan teknologi").build());
        Category sejarah = categoryRepository.save(Category.builder()
                .name("Sejarah").description("Buku-buku sejarah dan peradaban").build());
        Category filsafat = categoryRepository.save(Category.builder()
                .name("Filsafat").description("Buku-buku filsafat dan pemikiran").build());
        Category pemrograman = categoryRepository.save(Category.builder()
                .name("Pemrograman").description("Buku-buku pemrograman dan pengembangan perangkat lunak").build());

        // Buku
        bookRepository.saveAll(List.of(
                Book.builder()
                        .title("Laskar Pelangi")
                        .author("Andrea Hirata")
                        .isbn("978-602-241-001-1")
                        .synopsis("Novel yang mengisahkan perjuangan anak-anak Belitung dalam menuntut ilmu di sekolah miskin. Cerita yang menginspirasi tentang semangat belajar dan persahabatan sepuluh murid dan guru mereka di SD Muhammadiyah.")
                        .totalCopies(5).availableCopies(3).publishedYear(2005)
                        .publisher("Bentang Pustaka").category(fiksi).build(),
                Book.builder()
                        .title("Bumi Manusia")
                        .author("Pramoedya Ananta Toer")
                        .isbn("978-602-241-002-8")
                        .synopsis("Novel pertama dari Tetralogi Buru yang mengisahkan Minke, seorang pribumi yang mendapat pendidikan Eropa di era kolonial Belanda. Kisah cinta, perjuangan melawan ketidakadilan, dan kebangkitan kesadaran nasional.")
                        .totalCopies(4).availableCopies(2).publishedYear(1980)
                        .publisher("Hasta Mitra").category(fiksi).build(),
                Book.builder()
                        .title("Sapiens: Riwayat Singkat Umat Manusia")
                        .author("Yuval Noah Harari")
                        .isbn("978-602-241-003-5")
                        .synopsis("Buku yang membahas perjalanan umat manusia dari zaman prasejarah hingga modern. Harari mengupas bagaimana Homo sapiens mendominasi bumi melalui revolusi kognitif, pertanian, dan ilmiah.")
                        .totalCopies(3).availableCopies(3).publishedYear(2011)
                        .publisher("Gramedia").category(sejarah).build(),
                Book.builder()
                        .title("A Brief History of Time")
                        .author("Stephen Hawking")
                        .isbn("978-602-241-004-2")
                        .synopsis("Buku yang menjelaskan konsep-konsep kosmologi dan fisika seperti Big Bang, lubang hitam, dan teori relativitas dengan bahasa yang dapat dipahami oleh pembaca awam.")
                        .totalCopies(3).availableCopies(1).publishedYear(1988)
                        .publisher("Bantam Books").category(sains).build(),
                Book.builder()
                        .title("Clean Code: A Handbook of Agile Software Craftsmanship")
                        .author("Robert C. Martin")
                        .isbn("978-602-241-005-9")
                        .synopsis("Panduan praktis menulis kode yang bersih, mudah dibaca, dan mudah dipelihara. Membahas prinsip-prinsip desain perangkat lunak, refactoring, dan praktik terbaik dalam pengembangan perangkat lunak.")
                        .totalCopies(4).availableCopies(4).publishedYear(2008)
                        .publisher("Prentice Hall").category(pemrograman).build(),
                Book.builder()
                        .title("Spring in Action")
                        .author("Craig Walls")
                        .isbn("978-602-241-006-6")
                        .synopsis("Panduan komprehensif framework Spring untuk pengembangan aplikasi Java enterprise. Membahas Spring Boot, Spring MVC, Spring Data, Spring Security, dan ekosistem Spring modern.")
                        .totalCopies(3).availableCopies(2).publishedYear(2022)
                        .publisher("Manning").category(pemrograman).build(),
                Book.builder()
                        .title("Filosofi Teras")
                        .author("Henry Manampiring")
                        .isbn("978-602-241-007-3")
                        .synopsis("Buku yang memperkenalkan filosofi Stoa (Stoikisme) dalam konteks kehidupan modern di Indonesia. Membahas bagaimana ajaran filsuf Yunani dan Romawi kuno dapat diterapkan untuk mengelola emosi dan menghadapi tantangan hidup.")
                        .totalCopies(5).availableCopies(5).publishedYear(2018)
                        .publisher("Kompas").category(filsafat).build(),
                Book.builder()
                        .title("Design Patterns: Elements of Reusable Object-Oriented Software")
                        .author("Erich Gamma, Richard Helm, Ralph Johnson, John Vlissides")
                        .isbn("978-602-241-008-0")
                        .synopsis("Buku klasik tentang pola desain perangkat lunak berorientasi objek. Membahas 23 pola desain yang dikategorikan ke dalam creational, structural, dan behavioral patterns untuk memecahkan masalah desain yang umum.")
                        .totalCopies(2).availableCopies(2).publishedYear(1994)
                        .publisher("Addison-Wesley").category(pemrograman).build(),
                Book.builder()
                        .title("Pulang")
                        .author("Tere Liye")
                        .isbn("978-602-241-009-7")
                        .synopsis("Novel yang mengisahkan perjalanan hidup Bujang, seorang anak dari pedalaman Sumatra yang tumbuh menjadi pendekar dan menghadapi konflik antara tradisi dan modernitas. Kisah tentang pencarian jati diri dan arti pulang.")
                        .totalCopies(4).availableCopies(3).publishedYear(2015)
                        .publisher("Republika").category(fiksi).build(),
                Book.builder()
                        .title("Sejarah Indonesia Modern")
                        .author("M.C. Ricklefs")
                        .isbn("978-602-241-010-3")
                        .synopsis("Buku rujukan utama tentang sejarah Indonesia dari abad ke-13 hingga era reformasi. Membahas perkembangan politik, sosial, dan budaya Indonesia secara komprehensif dan akademis.")
                        .totalCopies(3).availableCopies(3).publishedYear(2008)
                        .publisher("Gadjah Mada University Press").category(sejarah).build()
        ));

        // Anggota
        Member member1 = memberRepository.save(Member.builder()
                .memberId("MBR001").fullName("Ahmad Fauzi").email("ahmad.fauzi@mail.com")
                .phone("081234567890").registrationDate(LocalDate.of(2024, 1, 15)).active(true).build());
        Member member2 = memberRepository.save(Member.builder()
                .memberId("MBR002").fullName("Siti Nurhaliza").email("siti.nurhaliza@mail.com")
                .phone("081234567891").registrationDate(LocalDate.of(2024, 2, 20)).active(true).build());
        Member member3 = memberRepository.save(Member.builder()
                .memberId("MBR003").fullName("Budi Santoso").email("budi.santoso@mail.com")
                .phone("081234567892").registrationDate(LocalDate.of(2024, 3, 10)).active(true).build());

        // Peminjaman
        List<Book> allBooks = bookRepository.findAll();
        Book laskarPelangi = allBooks.stream().filter(b -> b.getTitle().equals("Laskar Pelangi")).findFirst().orElseThrow();
        Book bumiManusia = allBooks.stream().filter(b -> b.getTitle().equals("Bumi Manusia")).findFirst().orElseThrow();
        Book briefHistory = allBooks.stream().filter(b -> b.getTitle().equals("A Brief History of Time")).findFirst().orElseThrow();

        loanRepository.saveAll(List.of(
                Loan.builder()
                        .book(laskarPelangi).member(member1)
                        .loanDate(LocalDate.of(2024, 10, 1)).dueDate(LocalDate.of(2024, 10, 15))
                        .status(Loan.LoanStatus.ACTIVE).build(),
                Loan.builder()
                        .book(bumiManusia).member(member1)
                        .loanDate(LocalDate.of(2024, 10, 5)).dueDate(LocalDate.of(2024, 10, 19))
                        .status(Loan.LoanStatus.ACTIVE).build(),
                Loan.builder()
                        .book(briefHistory).member(member2)
                        .loanDate(LocalDate.of(2024, 9, 20)).dueDate(LocalDate.of(2024, 10, 4))
                        .returnDate(LocalDate.of(2024, 10, 3))
                        .status(Loan.LoanStatus.RETURNED).build()
        ));

        log.info("Seeding data selesai.");

        // Embed buku ke VectorStore
        try {
            bookEmbeddingService.embedAllBooks();
        } catch (Exception e) {
            log.warn("Gagal embed buku ke VectorStore: {}", e.getMessage());
        }

        // Ingest tata tertib perpustakaan
        try {
            ragService.ingestLibraryRules();
        } catch (Exception e) {
            log.warn("Gagal ingest tata tertib: {}", e.getMessage());
        }
    }
}
