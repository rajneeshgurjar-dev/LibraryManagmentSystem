package com.innogent.libraryManagmentSystem.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class MemberResponseDto {
    private String name;
    private String email;
    private List<String> bookTitles;
}
