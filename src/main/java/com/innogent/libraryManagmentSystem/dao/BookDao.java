package com.innogent.libraryManagmentSystem.dao;

import com.innogent.libraryManagmentSystem.dto.BookResponseDto;
import com.innogent.libraryManagmentSystem.dto.BorrowBookResponseDto;
import com.innogent.libraryManagmentSystem.entity.Author;
import com.innogent.libraryManagmentSystem.entity.Book;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface BookDao {
    public Book insertBook(Book book , Long authorId);
    public Book updateBook(Long id,Book book);
    public Book deleteBook(Long id);
    public List<Book> findAllBook();
    public Book findBookById(Long id);
    public BorrowBookResponseDto borrowBook(Long memberId, Long bookId);
}
