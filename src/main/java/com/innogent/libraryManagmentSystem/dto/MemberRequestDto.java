package com.innogent.libraryManagmentSystem.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class MemberRequestDto {
    private String name;
    private String email;
    private String password;
}
