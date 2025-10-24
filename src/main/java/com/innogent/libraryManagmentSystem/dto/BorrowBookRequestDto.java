package com.innogent.libraryManagmentSystem.dto;

import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class BorrowBookRequestDto {
    private Long memberId;
    private Long bookId;
}
