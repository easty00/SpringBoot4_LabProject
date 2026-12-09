package com.inspirecamp7.myspringboot4lab.repository;

import com.inspirecamp7.myspringboot4lab.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    Optional<Book> findByIsbn(String isbn);
    boolean existsByIsbn(String isbn);
//    List<Book> findByAuthor(String author);
    List<Book> findByAuthorContainingIgnoreCase(String author);
    List<Book> findByTitleContainingIgnoreCase(String title);

    @Query("SELECT b FROM Book b LEFT JOIN FETCH b.bookDetail WHERE b.isbn = :isbn")
    Optional<Book> findByIsbnWithBookDetail(@Param("isbn") String isbn);

    @Query("SELECT b FROM Book b LEFT JOIN FETCH b.bookDetail WHERE b.id = :id")
    Optional<Book> findByIdWithBookDetail(@Param("id") Long id);

    // 특정 출판사의 모든 도서를 조회 (상세, 출판사까지 한 번에)
    @Query("SELECT b FROM Book b " + "LEFT JOIN FETCH b.bookDetail "
            + "LEFT JOIN FETCH b.publisher " + "WHERE b.publisher.id = :publisherId")
    List<Book> findByPublisherId(@Param("publisherId") Long publisherId);

    // 특정 출판사의 도서 수를 계산 (출판사를 지우기 전에 확인)
    Long countByPublisherId(Long publisherId);

    // ID로 도서를 조회하면서 BookDetail과 Publisher를 모두 즉시 로딩
    @Query("SELECT b FROM Book b " + "LEFT JOIN FETCH b.bookDetail "
            + "LEFT JOIN FETCH b.publisher " + "WHERE b.id = :id")
    Optional<Book> findByIdWithAllDetails(@Param("id") Long id);
}
