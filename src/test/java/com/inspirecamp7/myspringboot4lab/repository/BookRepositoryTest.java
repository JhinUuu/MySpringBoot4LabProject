package com.inspirecamp7.myspringboot4lab.repository;

import static org.assertj.core.api.Assertions.assertThat;

import com.inspirecamp7.myspringboot4lab.entity.Book;
import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@Transactional
class BookRepositoryTest {

    @Autowired
    private BookRepository bookRepository;

    @Test
    @DisplayName("도서 등록 테스트")
    void testCreateBook() {
        Book book = new Book("스프링 부트 입문", "홍길동", "9788956746425",
                LocalDate.of(2025, 5, 7), 30000);

        Book savedBook = bookRepository.save(book);

        assertThat(savedBook.getId()).isNotNull();
        assertThat(savedBook.getTitle()).isEqualTo("스프링 부트 입문");
        assertThat(bookRepository.findById(savedBook.getId())).isPresent();
    }

    @Test
    @DisplayName("ISBN으로 도서 조회 테스트")
    void testFindByIsbn() {
        Book book = bookRepository.save(new Book("스프링 부트 입문", "홍길동",
                "9788956746425", LocalDate.of(2025, 5, 7), 30000));

        var foundBook = bookRepository.findByIsbn("9788956746425");

        assertThat(foundBook).isPresent();
        assertThat(foundBook.get().getId()).isEqualTo(book.getId());
    }

    @Test
    @DisplayName("저자명으로 도서 목록 조회 테스트")
    void testFindByAuthor() {
        bookRepository.save(new Book("스프링 부트 입문", "홍길동", "9788956746425",
                LocalDate.of(2025, 5, 7), 30000));
        bookRepository.save(new Book("자바 프로그래밍", "홍길동", "9788956746432",
                LocalDate.of(2025, 4, 30), 35000));
        bookRepository.save(new Book("데이터베이스", "김철수", "9788956746433",
                LocalDate.of(2025, 3, 1), 28000));

        List<Book> books = bookRepository.findByAuthor("홍길동");

        assertThat(books).hasSize(2);
        assertThat(books).allMatch(book -> book.getAuthor().equals("홍길동"));
    }

    @Test
    @DisplayName("도서 정보 수정 테스트")
    void testUpdateBook() {
        Book book = bookRepository.save(new Book("기존 제목", "홍길동", "9788956746425",
                LocalDate.of(2025, 5, 7), 30000));

        Book foundBook = bookRepository.findById(book.getId()).orElseThrow();
        foundBook.setTitle("수정된 제목");
        foundBook.setPrice(40000);
        Book updatedBook = bookRepository.save(foundBook);

        assertThat(updatedBook.getTitle()).isEqualTo("수정된 제목");
        assertThat(updatedBook.getPrice()).isEqualTo(40000);
    }

    @Test
    @DisplayName("도서 삭제 테스트")
    void testDeleteBook() {
        Book book = bookRepository.save(new Book("삭제할 도서", "홍길동", "9788956746425",
                LocalDate.of(2025, 5, 7), 30000));
        Long bookId = book.getId();

        bookRepository.deleteById(bookId);

        assertThat(bookRepository.findById(bookId)).isEmpty();
    }
}
