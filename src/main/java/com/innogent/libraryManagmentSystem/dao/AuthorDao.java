package com.innogent.libraryManagmentSystem.dao;

import com.innogent.libraryManagmentSystem.entity.Author;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface AuthorDao {
    public Author insertAuthor(Author author);
    public Author updateAuthor(Long id,Author author);
    public Author deleteAuthor(Long id);
    public Author getAuthorById(Long id);
    public List<Author> getAllAuthors();
}
