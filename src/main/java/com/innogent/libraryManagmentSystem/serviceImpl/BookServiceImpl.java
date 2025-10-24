package com.innogent.libraryManagmentSystem.serviceImpl;

import com.innogent.libraryManagmentSystem.dao.BookDao;
import com.innogent.libraryManagmentSystem.dto.BookRequestDto;
import com.innogent.libraryManagmentSystem.dto.BookResponseDto;
import com.innogent.libraryManagmentSystem.dto.BorrowBookRequestDto;
import com.innogent.libraryManagmentSystem.dto.BorrowBookResponseDto;
import com.innogent.libraryManagmentSystem.entity.Book;
import com.innogent.libraryManagmentSystem.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookServiceImpl implements BookService {
    @Autowired
    private BookDao bookDao;

    @Override
    public BookRequestDto insertBook(BookRequestDto bookRequestDto) {
        Book book = bookDao.insertBook(bookRequestDtoToBook(bookRequestDto),bookRequestDto.getAutherId());
        return booktoBookRequestDto(book);
    }

    @Override
    public BookResponseDto updateBook(Long id, BookRequestDto bookRequestDto) {
        Book book = bookDao.updateBook(id, bookRequestDtoToBook(bookRequestDto));
        return booktoBookResponseDto(book);
    }

    @Override
    public BookResponseDto deleteBook(Long id) {
        Book book = bookDao.deleteBook(id);
        return booktoBookResponseDto(book);
    }

    @Override
    public List<BookResponseDto> findAllBook() {
        List<Book> books = bookDao.findAllBook();
        List<BookResponseDto> bookResponseDtos = new ArrayList<>();
        for (Book book : books) {
            bookResponseDtos.add(booktoBookResponseDto(book));
        }
        return bookResponseDtos;
    }

    @Override
    public BookResponseDto findBookById(Long id) {
        Book book = bookDao.findBookById(id);
        return booktoBookResponseDto(book);
    }

    @Override
    public BorrowBookResponseDto borrowBook(BorrowBookRequestDto borrowBookRequestDto) {
        return bookDao.borrowBook(borrowBookRequestDto.getMemberId(),borrowBookRequestDto.getBookId());
    }

    // Dto conversion
    public Book bookRequestDtoToBook(BookRequestDto bookRequestDto) {
        Book book = new Book();
        book.setTitle(bookRequestDto.getTitle());
        book.setStock(bookRequestDto.getStock());
        return book;
    }
    public BookResponseDto booktoBookResponseDto(Book book) {
        BookResponseDto bookResponseDto = new BookResponseDto();
        bookResponseDto.setTitle(book.getTitle());
        bookResponseDto.setStock(book.getStock());
        bookResponseDto.setAuthorName(book.getAuthor().getName());
        return bookResponseDto;
    }
    public BookRequestDto booktoBookRequestDto(Book  book) {
        BookRequestDto bookRequestDto = new BookRequestDto();
        bookRequestDto.setTitle(book.getTitle());
        bookRequestDto.setStock(book.getStock());
        bookRequestDto.setAutherId(book.getAuthor().getId());
        return bookRequestDto;
    }
}
