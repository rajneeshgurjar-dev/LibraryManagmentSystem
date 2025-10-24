package com.innogent.libraryManagmentSystem.service;

import com.innogent.libraryManagmentSystem.dto.BookRequestDto;
import com.innogent.libraryManagmentSystem.dto.BookResponseDto;
import com.innogent.libraryManagmentSystem.dto.BorrowBookRequestDto;
import com.innogent.libraryManagmentSystem.dto.BorrowBookResponseDto;
import com.innogent.libraryManagmentSystem.entity.Book;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface BookService {
    public BookRequestDto insertBook(BookRequestDto bookRequestDto);
    public BookResponseDto updateBook(Long id,BookRequestDto bookRequestDto);
    public BookResponseDto deleteBook(Long id);
    public List<BookResponseDto> findAllBook();
    public BookResponseDto findBookById(Long id);
    public BorrowBookResponseDto borrowBook(BorrowBookRequestDto borrowBookRequestDto);
}
