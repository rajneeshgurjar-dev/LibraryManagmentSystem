package com.innogent.libraryManagmentSystem.dto;

import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class BookResponseDto {
    private String title;
    private Integer stock;
    private String authorName;
}
