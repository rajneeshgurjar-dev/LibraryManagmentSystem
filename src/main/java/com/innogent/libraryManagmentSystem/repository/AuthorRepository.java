package com.innogent.libraryManagmentSystem.repository;

import com.innogent.libraryManagmentSystem.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {
    public Optional<Author> findById(Long id);
}
