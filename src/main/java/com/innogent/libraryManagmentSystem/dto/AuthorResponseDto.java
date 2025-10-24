package com.innogent.libraryManagmentSystem.dto;

import com.innogent.libraryManagmentSystem.entity.Book;
import lombok.*;

import java.util.HashSet;
import java.util.Set;


@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class AuthorResponseDto {
    private String name;
    Set<Book> books=new HashSet<Book>();
}
