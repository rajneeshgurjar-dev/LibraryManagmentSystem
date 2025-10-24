package com.innogent.libraryManagmentSystem.controller;

import com.innogent.libraryManagmentSystem.dto.BookRequestDto;
import com.innogent.libraryManagmentSystem.dto.BookResponseDto;
import com.innogent.libraryManagmentSystem.dto.BorrowBookRequestDto;
import com.innogent.libraryManagmentSystem.dto.BorrowBookResponseDto;
import com.innogent.libraryManagmentSystem.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/book")
public class BookController {
    @Autowired
    private BookService bookService;

    @PostMapping("/save")
    public ResponseEntity<BookRequestDto> create(@RequestBody BookRequestDto bookRequestDto) {
        return new ResponseEntity<>(bookService.insertBook(bookRequestDto), HttpStatus.OK);
    }
    @GetMapping("/show")
    public ResponseEntity<List<BookResponseDto>> showAll() {
        return new ResponseEntity<>(bookService.findAllBook(), HttpStatus.OK);
    }
    @GetMapping("/getById/{id}")
    public ResponseEntity<BookResponseDto> getBookById(@PathVariable("id") Long id){
        return new ResponseEntity<>(bookService.findBookById(id), HttpStatus.OK);
    }
    @DeleteMapping("/delete")
    public ResponseEntity<BookResponseDto> deleteBookById(@RequestParam("id") Long id){
        return new ResponseEntity<>(bookService.deleteBook(id), HttpStatus.OK);
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<BookResponseDto> update(@PathVariable("id")Long id,@RequestBody BookRequestDto bookRequestDto){
        return new ResponseEntity<>(bookService.updateBook(id, bookRequestDto),HttpStatus.OK);
    }
    @PostMapping("/borrowbook")
    public ResponseEntity<BorrowBookResponseDto> borrowBook(@RequestBody BorrowBookRequestDto borrowBookRequestDto){
        return new ResponseEntity<>(bookService.borrowBook(borrowBookRequestDto),HttpStatus.OK);
    }


}