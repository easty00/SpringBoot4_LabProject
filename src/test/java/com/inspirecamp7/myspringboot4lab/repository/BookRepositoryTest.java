package com.inspirecamp7.myspringboot4lab.repository;

import com.inspirecamp7.myspringboot4lab.entity.Book;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class BookRepositoryTest {

    @Autowired
    BookRepository bookRepository;

    @Test
    @Transactional
    @Rollback(value = false)
    void  testCreateBook() {
        //Given (준비단계)
        Book book1 = new Book();
        book1.setTitle("스프링 부트 입문");
        book1.setAuthor("홍길동");
        book1.setIsbn("9788956746425");
        book1.setPrice(30000);
        book1.setPublishDate(LocalDate.of(2025, 5, 7));

        //When  (실행단계)
        Book addedBook1 = bookRepository.save(book1);

        //Then  (검증단계)
        assertThat(addedBook1).isNotNull();
        assertThat(addedBook1.getId()).isNotNull();
        assertThat(addedBook1.getTitle()).isEqualTo("스프링 부트 입문");

        //Given (준비단계)
        Book book2 = new Book();
        book2.setTitle("JPA 프로그래밍");
        book2.setAuthor("박둘리");
        book2.setIsbn("9788956746432");
        book2.setPrice(35000);
        book2.setPublishDate(LocalDate.of(2025, 4, 30));
        //When  (실행단계)
        Book addedBook2 = bookRepository.save(book2);
        //Then  (검증단계)
        assertThat(addedBook2).isNotNull();
        assertThat(addedBook2.getId()).isNotNull();
        assertThat(addedBook2.getAuthor()).isEqualTo("박둘리");

    }

    @Test
    @Transactional(readOnly = true)
    void  testFindByIsbn() {

        Optional<Book> optionalBook = bookRepository.findByIsbn("9788956746425");

        assertThat(optionalBook).isNotEmpty();
        //Optional이 담고 있는 Book이 값을 가지고 있으면?
        if(optionalBook.isPresent()) {
            Book existBook = optionalBook.get();
            assertThat(existBook.getIsbn()).isEqualTo("9788956746425");
        }
        optionalBook.ifPresent(book -> System.out.println(book.getTitle()));

    }

    @Test
    @Transactional(readOnly = true)
    void  testFindByAuthor() {
        List<Book> listBook = bookRepository.findByAuthor("박둘리");
        assertThat(listBook).isNotEmpty();
        assertThat(listBook.get(0).getAuthor()).isEqualTo("박둘리");

        listBook.forEach(book -> System.out.println(book.getTitle()));
    }

    @Test
    @Transactional
    @Rollback(value = false)
    void  testUpdateBook() {
        Book book = bookRepository.findByIsbn("9788956746425").orElseGet(() -> new Book());
        book.setPrice(30000);
        assertThat(book.getPrice()).isEqualTo(30000);

    }

    @Test
    @Transactional
    void  testDeleteBook() {
        Book existBook = bookRepository.findByIsbn("9788956746432")
                .orElseThrow(() -> new RuntimeException("도서를 찾을 수 없습니다."));
        assertThat(existBook.getIsbn()).isNotNull();

        bookRepository.delete(existBook);

        Optional<Book> optionalBook = bookRepository.findByIsbn("9788956746432");
        assertThat(optionalBook).isEmpty();

    }


}