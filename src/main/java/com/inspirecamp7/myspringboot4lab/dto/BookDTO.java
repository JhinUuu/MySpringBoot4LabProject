package com.inspirecamp7.myspringboot4lab.dto;

import com.inspirecamp7.myspringboot4lab.entity.Book;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

/** 도서 API에서 사용하는 요청/응답 DTO 모음 */
public class BookDTO {

    private BookDTO() {
    }

    /** 도서 생성 요청 DTO */
    public static class BookCreateRequest {
        @NotBlank(message = "도서 제목은 필수입니다.")
        @Size(max = 200, message = "도서 제목은 200자를 초과할 수 없습니다.")
        private String title;

        @NotBlank(message = "저자명은 필수입니다.")
        @Size(max = 100, message = "저자명은 100자를 초과할 수 없습니다.")
        private String author;

        @NotBlank(message = "ISBN은 필수입니다.")
        @Size(max = 20, message = "ISBN은 20자를 초과할 수 없습니다.")
        private String isbn;

        @NotNull(message = "출판일은 필수입니다.")
        private LocalDate publishDate;

        @NotNull(message = "가격은 필수입니다.")
        @PositiveOrZero(message = "가격은 0 이상이어야 합니다.")
        private Integer price;

        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }
        public String getAuthor() { return author; }
        public void setAuthor(String author) { this.author = author; }
        public String getIsbn() { return isbn; }
        public void setIsbn(String isbn) { this.isbn = isbn; }
        public LocalDate getPublishDate() { return publishDate; }
        public void setPublishDate(LocalDate publishDate) { this.publishDate = publishDate; }
        public Integer getPrice() { return price; }
        public void setPrice(Integer price) { this.price = price; }
    }

    /** 도서 수정 요청 DTO: 전달된 필드만 수정 */
    public static class BookUpdateRequest {
        @Size(max = 200, message = "도서 제목은 200자를 초과할 수 없습니다.")
        private String title;

        @Size(max = 100, message = "저자명은 100자를 초과할 수 없습니다.")
        private String author;

        @Size(max = 20, message = "ISBN은 20자를 초과할 수 없습니다.")
        private String isbn;

        private LocalDate publishDate;

        @PositiveOrZero(message = "가격은 0 이상이어야 합니다.")
        private Integer price;

        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }
        public String getAuthor() { return author; }
        public void setAuthor(String author) { this.author = author; }
        public String getIsbn() { return isbn; }
        public void setIsbn(String isbn) { this.isbn = isbn; }
        public LocalDate getPublishDate() { return publishDate; }
        public void setPublishDate(LocalDate publishDate) { this.publishDate = publishDate; }
        public Integer getPrice() { return price; }
        public void setPrice(Integer price) { this.price = price; }
    }

    /** 클라이언트에 반환하는 도서 응답 DTO */
    public static class BookResponse {
        private Long id;
        private String title;
        private String author;
        private String isbn;
        private LocalDate publishDate;
        private Integer price;

        public BookResponse() {
        }

        public static BookResponse fromEntity(Book book) {
            BookResponse response = new BookResponse();
            response.setId(book.getId());
            response.setTitle(book.getTitle());
            response.setAuthor(book.getAuthor());
            response.setIsbn(book.getIsbn());
            response.setPublishDate(book.getPublishDate());
            response.setPrice(book.getPrice());
            return response;
        }

        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }
        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }
        public String getAuthor() { return author; }
        public void setAuthor(String author) { this.author = author; }
        public String getIsbn() { return isbn; }
        public void setIsbn(String isbn) { this.isbn = isbn; }
        public LocalDate getPublishDate() { return publishDate; }
        public void setPublishDate(LocalDate publishDate) { this.publishDate = publishDate; }
        public Integer getPrice() { return price; }
        public void setPrice(Integer price) { this.price = price; }
    }
}
