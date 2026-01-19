package com.example.bankcards.repository;

import com.example.bankcards.entity.Card;
import com.example.bankcards.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;

@Repository
public interface CardRepository extends JpaRepository<Card, Long> {

    Page<Card> findAllByUser(User user,
                             Pageable pageable);

    @Query("SELECT c FROM Card c JOIN c.user u WHERE u.username = :username")
    Page<Card> findByUsername(@Param("username") String username, Pageable pageable);
}
