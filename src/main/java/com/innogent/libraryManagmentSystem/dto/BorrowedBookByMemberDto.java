package com.innogent.libraryManagmentSystem.dto;

import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class BorrowedBookByMemberDto {
    String BookTitle;
    String BookAuthor;
}
