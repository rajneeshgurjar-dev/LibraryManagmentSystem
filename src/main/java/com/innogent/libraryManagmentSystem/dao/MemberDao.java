package com.innogent.libraryManagmentSystem.dao;

import com.innogent.libraryManagmentSystem.dto.BorrowBookResponseDto;
import com.innogent.libraryManagmentSystem.dto.BorrowedBookByMemberDto;
import com.innogent.libraryManagmentSystem.entity.Author;
import com.innogent.libraryManagmentSystem.entity.Member;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface MemberDao {
    public Member insertMember(Member member);
    public List<Member> getAllMember();
    public Member getMemberById(Long id);
    public Member deleteMember(Long id);
    public Member updateMember(Long id,Member member);
    public List<BorrowedBookByMemberDto> getBorrowedBooksByMember(Long memberId);
}

