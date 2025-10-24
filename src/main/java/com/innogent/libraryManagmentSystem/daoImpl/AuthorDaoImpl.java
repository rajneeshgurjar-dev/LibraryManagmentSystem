package com.innogent.libraryManagmentSystem.daoImpl;

import com.innogent.libraryManagmentSystem.dao.AuthorDao;
import com.innogent.libraryManagmentSystem.entity.Author;
import com.innogent.libraryManagmentSystem.repository.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AuthorDaoImpl implements AuthorDao {
    @Autowired
    private AuthorRepository authorRepository;

    @Override
    public Author insertAuthor(Author author) {
        return authorRepository.save(author);
    }

    @Override
    public Author updateAuthor(Long id,Author author) {
       Author author1=authorRepository.findById(id).orElseThrow(()-> new RuntimeException("Author not found"));
        if(author!=null){
            if(author1.getName()!=null){
                author1.setName(author.getName());
            }
            if(author1.getEmail()!=null){
                author1.setEmail(author.getEmail());
            }
            return authorRepository.save(author1);
        }
        return null;
    }

    @Override
    public Author deleteAuthor(Long id) {
        Author author = authorRepository.findById(id).get();
        authorRepository.delete(author);
        return author;
    }

    @Override
    public Author getAuthorById(Long id) {
        return authorRepository.findById(id).get();
    }

    @Override
    public List<Author> getAllAuthors() {
        return authorRepository.findAll();
    }
}
