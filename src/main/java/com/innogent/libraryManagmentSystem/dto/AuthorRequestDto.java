package com.innogent.libraryManagmentSystem.dto;

import com.innogent.libraryManagmentSystem.entity.Book;
import jakarta.persistence.CascadeType;
import jakarta.persistence.OneToMany;
import lombok.*;

import java.util.HashSet;
import java.util.Set;
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class AuthorRequestDto {
    private String name;
    private String email;
}
