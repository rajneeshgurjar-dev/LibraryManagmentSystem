package com.innogent.libraryManagmentSystem.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class BookRequestDto {
    private String title;
    private Integer stock;
    private Long autherId;
}
