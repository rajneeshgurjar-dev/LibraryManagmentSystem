package com.innogent.libraryManagmentSystem.controller;

import com.innogent.libraryManagmentSystem.dto.AuthorRequestDto;
import com.innogent.libraryManagmentSystem.dto.AuthorResponseDto;
import com.innogent.libraryManagmentSystem.entity.Author;
import com.innogent.libraryManagmentSystem.service.AuthorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/author")
public class AuthorController {

    @Autowired
    private AuthorService authorService;

    @PostMapping("/save")
    public ResponseEntity<AuthorResponseDto> create(@RequestBody AuthorRequestDto authorRequestDto) {
        return new ResponseEntity<>(authorService.insertAuthor(authorRequestDto), HttpStatus.OK);
    }
    @GetMapping("/show")
    public ResponseEntity<List<AuthorResponseDto>> showAll() {
        return new ResponseEntity<>(authorService.getAllAuthors(), HttpStatus.OK);
    }
    @GetMapping("/getById/{id}")
    public ResponseEntity<AuthorResponseDto> getAuthorById(@PathVariable("id") Long id){
        return new ResponseEntity<>(authorService.getAuthorById(id), HttpStatus.OK);
    }
    @DeleteMapping("/delete")
    public ResponseEntity<AuthorResponseDto> deleteAuthorById(@RequestParam("id") Long id){
        return new ResponseEntity<>(authorService.deleteAuthor(id), HttpStatus.OK);
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<AuthorResponseDto> update(@PathVariable("id")Long id,@RequestBody AuthorRequestDto authorRequestDto){
        return new ResponseEntity<>(authorService.updateAuthor(id, authorRequestDto),HttpStatus.OK);
    }

}
