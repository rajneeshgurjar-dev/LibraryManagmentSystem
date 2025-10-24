package com.innogent.libraryManagmentSystem.dto;

import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class BorrowBookResponseDto {
    private Long memberId;
    private Long bookId;
    private String bookTitles;
    private String bookAuthors;
}
