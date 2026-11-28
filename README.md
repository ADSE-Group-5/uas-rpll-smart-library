# Asisten Perpustakaan Cerdas (Smart Library Assistant)

Aplikasi Asisten Perpustakaan Cerdas berbasis **Spring Boot 4** dan **Spring AI 2.0** yang menyediakan fitur pencarian buku semantik, chatbot cerdas dengan tool calling, dan RAG (Retrieval-Augmented Generation) untuk tanya jawab tata tertib perpustakaan.

## Fitur Utama

1. **Pencarian Semantik Buku**: Mencari buku berdasarkan makna/konteks menggunakan embedding dan VectorStore (pgvector).
2. **Chatbot Cerdas**: Asisten AI yang dapat menjawab pertanyaan tentang perpustakaan dengan mengakses database secara real-time melalui tool calling.
3. **RAG Tata Tertib**: Menjawab pertanyaan seputar aturan perpustakaan berdasarkan dokumen tata tertib yang telah diindeks.
4. **Manajemen Perpustakaan**: CRUD untuk buku, anggota, kategori, dan peminjaman dengan Hibernate/JPA.

## Teknologi

| Komponen | Teknologi |
|----------|-----------|
| Backend | Spring Boot 4.0.7, Java 21 |
| AI Framework | Spring AI 2.0.1 |
| Database | PostgreSQL 16 + pgvector |
| ORM | Hibernate / Spring Data JPA |
| Template Engine | Thymeleaf |
| AI Model | OpenAI GPT-4o-mini |
| Embedding | OpenAI text-embedding-ada-002 |
| Containerization | Docker Compose |

## Prasyarat

- **JDK 21** atau lebih baru
- **Maven 3.9+**
- **Docker** dan **Docker Compose**
- **API Key OpenAI** (bisa diperoleh di https://platform.openai.com)

## Cara Menjalankan

### 1. Clone Repository

```bash
git clone <URL_REPOSITORY>
cd smart-library-assistant
```

### 2. Jalankan Database PostgreSQL

```bash
docker-compose up -d
```

Perintah ini akan menjalankan PostgreSQL 16 dengan ekstensi pgvector di port 5432.

### 3. Set API Key OpenAI

**Linux/Mac:**
```bash
export OPENAI_API_KEY=sk-your-api-key-here
```

**Windows (PowerShell):**
```powershell
$env:OPENAI_API_KEY="sk-your-api-key-here"
```

**Windows (CMD):**
```cmd
set OPENAI_API_KEY=sk-your-api-key-here
```

### 4. Build dan Jalankan Aplikasi

```bash
mvn clean install -DskipTests
mvn spring-boot:run
```

### 5. Akses Aplikasi

- **Halaman Chat**: http://localhost:8080/chat
- **Pencarian Buku**: http://localhost:8080/search
- **Daftar Buku**: http://localhost:8080/books

## Struktur Proyek

```
src/main/java/com/smartlibrary/
├── SmartLibraryApplication.java        # Main class
├── config/
│   ├── AiConfig.java                   # Konfigurasi ChatClient dan ChatMemory
│   └── DataSeeder.java                 # Data awal (seed) buku, anggota, peminjaman
├── entity/
│   ├── Book.java                       # Entitas Buku
│   ├── Category.java                   # Entitas Kategori
│   ├── Member.java                     # Entitas Anggota
│   ├── Loan.java                       # Entitas Peminjaman
│   ├── ChatSession.java               # Entitas Sesi Chat
│   └── ChatMessage.java               # Entitas Pesan Chat
├── repository/
│   ├── BookRepository.java            # Repository Buku
│   ├── CategoryRepository.java        # Repository Kategori
│   ├── MemberRepository.java          # Repository Anggota
│   ├── LoanRepository.java            # Repository Peminjaman
│   ├── ChatSessionRepository.java     # Repository Sesi Chat
│   └── ChatMessageRepository.java     # Repository Pesan Chat
├── service/
│   ├── BookService.java               # Service Buku
│   ├── CategoryService.java           # Service Kategori
│   ├── MemberService.java             # Service Anggota
│   ├── LoanService.java               # Service Peminjaman
│   └── ChatHistoryService.java        # Service Riwayat Chat
├── ai/
│   ├── LibraryTools.java              # Tool calling untuk AI
│   ├── BookEmbeddingService.java      # Embedding buku ke VectorStore
│   ├── RagService.java                # RAG tata tertib perpustakaan
│   └── ChatbotService.java            # Service chatbot utama
└── controller/
    ├── ChatController.java            # Controller halaman chat
    ├── SearchController.java          # Controller pencarian buku
    └── BookController.java            # Controller daftar buku
```

## Contoh Penggunaan Chatbot

- "Apakah buku Laskar Pelangi tersedia?"
- "Cek status peminjaman anggota MBR001"
- "Rekomendasikan buku tentang pemrograman"
- "Berapa denda keterlambatan pengembalian buku?"
- "Berapa lama buku boleh dipinjam?"

## Anggota Kelompok

| No | Nama | NIM |
|----|------|-----|
| 1 | Narendra Yusuf Khaerudin | 12409011030064 |
| 2 | Nayla Taqiyya | 12409011010002 |
| 3 | Adelia Dheanty | 12409011010023 |

## Lisensi

Proyek ini dibuat untuk keperluan Ujian Akhir Semester mata kuliah Rekayasa Perangkat Lunak Lanjut,
Program Studi Teknik Informatika, UIN Syarif Hidayatullah Jakarta.
