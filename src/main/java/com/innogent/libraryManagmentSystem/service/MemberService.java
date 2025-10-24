package com.innogent.libraryManagmentSystem.service;

import com.innogent.libraryManagmentSystem.dto.BorrowedBookByMemberDto;
import com.innogent.libraryManagmentSystem.dto.MemberRequestDto;
import com.innogent.libraryManagmentSystem.dto.MemberResponseDto;
import com.innogent.libraryManagmentSystem.entity.Member;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface MemberService {
    public MemberRequestDto insertMember(MemberRequestDto memberRequestDto);
    public List<MemberResponseDto> getAllMember();
    public MemberResponseDto getMemberById(Long id);
    public MemberResponseDto deleteMember(Long id);
    public MemberResponseDto updateMember(Long id,MemberRequestDto memberRequestDto);
    public List<BorrowedBookByMemberDto> getBorrowedBooksByMember(Long memberId);
}
