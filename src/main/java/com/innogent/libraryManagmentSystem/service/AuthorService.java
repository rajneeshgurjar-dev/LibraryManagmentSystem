package com.innogent.libraryManagmentSystem.service;

import com.innogent.libraryManagmentSystem.dto.AuthorRequestDto;
import com.innogent.libraryManagmentSystem.dto.AuthorResponseDto;
import com.innogent.libraryManagmentSystem.entity.Author;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface AuthorService {
    public AuthorResponseDto insertAuthor(AuthorRequestDto author);
    public AuthorResponseDto updateAuthor(Long id,AuthorRequestDto author);
    public AuthorResponseDto deleteAuthor(Long id);
    public AuthorResponseDto getAuthorById(Long id);
    public List<AuthorResponseDto> getAllAuthors();
}
