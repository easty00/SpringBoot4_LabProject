package com.inspirecamp7.myspringboot4lab.service;

import com.inspirecamp7.myspringboot4lab.controller.dto.BookDTO;
import com.inspirecamp7.myspringboot4lab.entity.Book;
import com.inspirecamp7.myspringboot4lab.exception.BusinessException;
import com.inspirecamp7.myspringboot4lab.exception.ErrorCode;
import com.inspirecamp7.myspringboot4lab.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Stream;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class BookService {
    
    //요청 검증
    //데이터 변환
    //저장소 호출
    private final BookRepository bookRepository;

    public List<BookDTO.BookResponse> getAllBooks() {
//        List<Book> bookList = bookRepository.findAll();
//        Stream<Book> bookStream = bookList.stream();
//        Stream<BookDTO.BookResponse> dtoResponseStream =
//                bookStream.map(entity -> BookDTO.BookResponse.fromEntity(entity));
//        List<BookDTO.BookResponse> dtoResponseList = dtoResponseStream.toList();
//        return dtoResponseList;
        return bookRepository.findAll()
                .stream()
                .map(BookDTO.BookResponse::fromEntity)
                .toList();
    }

    public BookDTO.BookResponse getBookById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND,
                        "Book", "id", id));
        return BookDTO.BookResponse.fromEntity(book);
    }

    public BookDTO.BookResponse getBookByIsbn(String isbn) {
        Book book = bookRepository.findByIsbn(isbn)
                .orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND,
                        "Book", "isbn", isbn));
        return BookDTO.BookResponse.fromEntity(book);
    }

    public List<BookDTO.BookResponse> getBooksByAuthor(String author) {
        return bookRepository.findByAuthor(author)
                .stream()
                .map(BookDTO.BookResponse::fromEntity)
                .toList();
    }

    @Transactional
    public BookDTO.BookResponse createBook(BookDTO.BookCreateRequest request) {
        //ISBN이 중복되는지 체크. 중복이면 익셉션이 발생하게 한다.
        if(bookRepository.existsByIsbn(request.getIsbn())) {
            //throw new BusinessException("이미 존재하는 ISBN입니다.", HttpStatus.CONFLICT);
            throw new BusinessException(ErrorCode.ISBN_DUPLICATE,request.getIsbn());
        }
        //Request DTO => Entity로 변환
        Book book = request.toEntity();
        Book savedBook = bookRepository.save(book);
        //Entity => Response DTO로 변환
        //저장하는 학생을 DTO로 변환하여 집어넣음
        return BookDTO.BookResponse.fromEntity(savedBook);
    }

    @Transactional
    public BookDTO.BookResponse updateBook(Long id, BookDTO.BookUpdateRequest request) {

        Book existBook = bookRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND,
                        "Book", "id", id));

        //변경이 필요한 필드만 업데이트
        if(request.getTitle() != null) {
            existBook.setTitle(request.getTitle());
        }

        if(request.getAuthor() != null) {
            existBook.setAuthor(request.getAuthor());
        }

        if(request.getPrice() != null) {
            existBook.setPrice(request.getPrice());
        }

        if(request.getPublishDate() != null) {
            existBook.setPublishDate(request.getPublishDate());
        }

        return BookDTO.BookResponse.fromEntity(existBook);
    }

    @Transactional
    public void deleteBook(Long id) {
        if(!bookRepository.existsById(id)) {
            throw new BusinessException(ErrorCode.RESOURCE_NOT_FOUND,
                    "Book", "id", id);
        }
        bookRepository.deleteById(id);
    }

}
