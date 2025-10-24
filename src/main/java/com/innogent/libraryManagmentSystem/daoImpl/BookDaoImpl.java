package com.innogent.libraryManagmentSystem.daoImpl;

import com.innogent.libraryManagmentSystem.dao.BookDao;
import com.innogent.libraryManagmentSystem.dto.BookResponseDto;
import com.innogent.libraryManagmentSystem.dto.BorrowBookResponseDto;
import com.innogent.libraryManagmentSystem.entity.Author;
import com.innogent.libraryManagmentSystem.entity.Book;
import com.innogent.libraryManagmentSystem.entity.Member;
import com.innogent.libraryManagmentSystem.repository.AuthorRepository;
import com.innogent.libraryManagmentSystem.repository.BookRepository;
import com.innogent.libraryManagmentSystem.repository.MemberRepository;
import com.innogent.libraryManagmentSystem.service.AuthorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BookDaoImpl implements BookDao {
    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private AuthorRepository authorRepository;

    @Autowired
    private MemberRepository memberRepository;

    @Override
    public Book insertBook(Book book,Long authorId) {
        Author author=authorRepository.findById(authorId).get();
        book.setAuthor(author);
        return bookRepository.save(book);

    }
    @Override
    public Book updateBook(Long id, Book book) {
        return null;
    }

    @Override
    public Book deleteBook(Long id) {
        Book book =  bookRepository.findById(id).get();
        bookRepository.delete(book);
        return book;
    }

    @Override
    public List<Book> findAllBook() {
        return bookRepository.findAll();
    }

    @Override
    public Book findBookById(Long id) {
        return bookRepository.findById(id).get();
    }

    @Transactional
    @Override
    public BorrowBookResponseDto borrowBook(Long memberId, Long bookId) {
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new RuntimeException("Member not found"));

        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));


        if (book.getStock() < 1) {
            throw new RuntimeException("Book out of stock!");
        }

        book.setStock(book.getStock() - 1);

        member.getBorrowedBooks().add(book);

        memberRepository.save(member);
        bookRepository.save(book);

        BorrowBookResponseDto borrowBookResponseDto = new BorrowBookResponseDto();
        borrowBookResponseDto.setMemberId(member.getId());
        borrowBookResponseDto.setBookId(book.getId());
        borrowBookResponseDto.setBookTitles(book.getTitle());
        borrowBookResponseDto.setBookAuthors(book.getAuthor().getName());

        return borrowBookResponseDto;
    }
}
