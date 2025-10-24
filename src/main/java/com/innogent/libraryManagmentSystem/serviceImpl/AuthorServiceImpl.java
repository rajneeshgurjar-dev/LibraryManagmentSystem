package com.innogent.libraryManagmentSystem.serviceImpl;

import com.innogent.libraryManagmentSystem.dao.AuthorDao;
import com.innogent.libraryManagmentSystem.dto.AuthorRequestDto;
import com.innogent.libraryManagmentSystem.dto.AuthorResponseDto;
import com.innogent.libraryManagmentSystem.entity.Author;

import com.innogent.libraryManagmentSystem.service.AuthorService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AuthorServiceImpl implements AuthorService {
    @Autowired
    private AuthorDao authorDao;


    @Override
    public AuthorResponseDto insertAuthor(AuthorRequestDto authorRequestDto) {
        Author author1=authorDao.insertAuthor(authorRequestDtotoEntity(authorRequestDto));
        return entitytoAuthorResponseDto(author1);
    }

    @Override
    public AuthorResponseDto updateAuthor(Long id, AuthorRequestDto authorRequestDto) {
        Author author1=authorDao.updateAuthor(id, authorRequestDtotoEntity(authorRequestDto));
        return entitytoAuthorResponseDto(author1);
    }

    @Override
    public AuthorResponseDto deleteAuthor(Long id) {
        return  entitytoAuthorResponseDto(authorDao.deleteAuthor(id));
    }

    @Override
    public AuthorResponseDto getAuthorById(Long id) {
        return entitytoAuthorResponseDto(authorDao.getAuthorById(id));
    }

    @Override
    public List<AuthorResponseDto> getAllAuthors() {
        List<Author> authors=authorDao.getAllAuthors();
        List<AuthorResponseDto> authorResponseDtos=new ArrayList<>();
        for(Author author:authors){
            authorResponseDtos.add(entitytoAuthorResponseDto(author));
        }
        return authorResponseDtos;
    }


    //dto conversion
    public Author authorRequestDtotoEntity(AuthorRequestDto authorRequestDto) {
        Author author=new Author();
        author.setName(authorRequestDto.getName());
        author.setEmail(authorRequestDto.getEmail());
        return author;
    }
    public AuthorResponseDto entitytoAuthorResponseDto(Author author) {
        AuthorResponseDto authorResponseDto=new AuthorResponseDto();
        authorResponseDto.setName(author.getName());
        authorResponseDto.getBooks().addAll(author.getBooks());
        return authorResponseDto;
    }

}
