package com.inspirecamp7.myspringboot4lab.controller;

import com.inspirecamp7.myspringboot4lab.controller.dto.BookDTO;
import com.inspirecamp7.myspringboot4lab.service.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    //전체 도서 조회
    @GetMapping
    public ResponseEntity<List<BookDTO.Response>> getAllBooks() {
        List<BookDTO.Response> books = bookService.getAllBooks();
        return ResponseEntity.ok(books);
    }
    // id로 도서 조회
    @GetMapping("/{id}")
    public ResponseEntity<BookDTO.Response> getBookById(@PathVariable Long id) {

        BookDTO.Response book = bookService.getBookById(id);
        return ResponseEntity.ok(book);
    }
    //isbn 조회
    @GetMapping("/isbn/{isbn}")
    public ResponseEntity<BookDTO.Response> getBookByIsbn(@PathVariable String isbn) {
        BookDTO.Response book = bookService.getBookByIsbn(isbn);
        return ResponseEntity.ok(book);
    }
    //저자로 도서 조회
    @GetMapping("/search/author")
    public ResponseEntity<List<BookDTO.Response>> searchByAuthor(@RequestParam String author) {
        List<BookDTO.Response> books = bookService.getBooksByAuthor(author);
        return ResponseEntity.ok(books);
    }

//    @GetMapping("/author/{author}")
//    public ResponseEntity<List<BookDTO.Response>> getBooksByAuthor(@PathVariable String author) {
//        List<BookDTO.Response> books = bookService.getBooksByAuthor(author);
//        return ResponseEntity.ok(books);
//    }

    // 제목으로 도서 조회
    @GetMapping("/search/title")
    public ResponseEntity<List<BookDTO.Response>> searchByTitle(@RequestParam String title) {
        List<BookDTO.Response> books = bookService.getBooksByTitle(title);
        return ResponseEntity.ok(books);
    }

        // 도서등록
    @PostMapping
    public ResponseEntity<BookDTO.Response> createBook(
            @Valid @RequestBody BookDTO.Request createRequest) {

        BookDTO.Response createBook = bookService.createBook(createRequest);
        return new ResponseEntity<>(createBook, HttpStatus.CREATED);

    }

    @PutMapping("/{id}")
    public ResponseEntity<BookDTO.Response> updateBook(
            @PathVariable Long id,
            @Valid @RequestBody BookDTO.Request updateRequest) {
        BookDTO.Response updatedBook = bookService.updateBook(id, updateRequest);
        return ResponseEntity.ok(updatedBook);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}")
    public ResponseEntity<BookDTO.Response> patchBook(
            @PathVariable Long id,
            @Valid @RequestBody BookDTO.PatchRequest updateRequest) {
        BookDTO.Response updatedBook = bookService.patchBook(id, updateRequest);
        return ResponseEntity.ok(updatedBook);
    }

    @PatchMapping("/{id}/detail")
    public ResponseEntity<BookDTO.Response> patchBookDetail(
            @PathVariable Long id,
            @Valid @RequestBody BookDTO.BookDetailPatchRequest updateRequest) {
        BookDTO.Response updatedBook = bookService.patchBookDetail(id, updateRequest);
        return ResponseEntity.ok(updatedBook);
    }

}