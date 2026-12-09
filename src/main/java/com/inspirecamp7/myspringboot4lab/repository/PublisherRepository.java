package com.inspirecamp7.myspringboot4lab.repository;

import com.inspirecamp7.myspringboot4lab.entity.Publisher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface PublisherRepository extends JpaRepository<Publisher, Long> {

    Optional<Publisher> findByName(String name);

    // 출판사 + 그 출판사의 책들 + 각 책의 상세까지 쿼리 한 번에 가져온다
    @Query("SELECT p FROM Publisher p " + "LEFT JOIN FETCH p.books b "
            + "LEFT JOIN FETCH b.bookDetail " + "Where p.id = :id")
    Optional<Publisher> findByIdWithBooks(@Param("id") Long id);

    boolean existsByName(String name);
}
