package com.inspirecamp7.myspringboot4lab.controller.dto;

import com.inspirecamp7.myspringboot4lab.entity.Book;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

public class BookDTO {
    //도서 생성 시 사용되는 DTO
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class BookCreateRequest {

        @NotBlank(message = "도서명 입력이 필요합니다")
        @Size(max = 100, message = "도서명은 100자를 넘을 수 없습니다.")
        private String title;

        @NotBlank(message = "저자명 입력이 필요합니다")
        @Size(max = 30, message = "저자명은 30자를 넘을 수 없습니다.")
        private String author;

        @NotBlank(message = "ISBN 입력이 필요합니다")
        @Size(max = 13, message = "ISBN은 13자를 넘을 수 없습니다.")
        private String isbn;

        @NotNull(message = "가격 등록이 필요합니다.")
        private Integer price;

        @NotNull(message = "입고일 입력이 필요합니다.")
        private LocalDate publishDate;

        public Book toEntity() {
            return Book.builder()
                    .title(title)
                    .author(author)
                    .isbn(isbn)
                    .price(price)
                    .publishDate(publishDate)
                    .build();
        }
    }
    //도서 정보 업데이트 시 사용되는 DTO
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class BookUpdateRequest {

        private Integer price;

        @Size(max = 100, message = "도서명은 100자를 넘을 수 없습니다.")
        private String title;

        @Size(max = 30, message = "저자명은 30자를 넘을 수 없습니다.")
        private String author;

        private LocalDate publishDate;

    }
    //클라이언트에게 반환되는 도서 정보 DTO
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class BookResponse {
        private Long id;
        private String title;
        private String author;
        private String isbn;
        private Integer price;
        private LocalDate publishDate;

        public static BookResponse fromEntity(Book book) {
            return BookResponse.builder()
                    .id(book.getId())
                    .title(book.getTitle())
                    .author(book.getAuthor())
                    .isbn(book.getIsbn())
                    .price(book.getPrice())
                    .publishDate(book.getPublishDate())
                    .build();
        }
    }

}
