package com.innogent.libraryManagmentSystem.serviceImpl;

import com.innogent.libraryManagmentSystem.dao.MemberDao;
import com.innogent.libraryManagmentSystem.dto.BorrowedBookByMemberDto;
import com.innogent.libraryManagmentSystem.dto.MemberRequestDto;
import com.innogent.libraryManagmentSystem.dto.MemberResponseDto;
import com.innogent.libraryManagmentSystem.entity.Book;
import com.innogent.libraryManagmentSystem.entity.Member;
import com.innogent.libraryManagmentSystem.service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MemberServiceImpl implements MemberService {
    @Autowired
    private MemberDao memberDao;

    @Override
    public MemberRequestDto insertMember(MemberRequestDto memberRequestDto) {
        Member member = memberDao.insertMember(memberRequestDtoToMember(memberRequestDto));
        return memberToMemberRequestDto(member);
    }

    @Override
    public List<MemberResponseDto> getAllMember() {
        List<Member> members = memberDao.getAllMember();
        List<MemberResponseDto> memberResponseDtos = new ArrayList<>();
        for (Member member : members) {
            memberResponseDtos.add(memberToMemberResponseDto(member));
        }
        return memberResponseDtos;
    }

    @Override
    public MemberResponseDto getMemberById(Long id) {
        return memberToMemberResponseDto(memberDao.getMemberById(id));
    }

    @Override
    public MemberResponseDto deleteMember(Long id) {
        return memberToMemberResponseDto(memberDao.deleteMember(id));
    }

    @Override
    public MemberResponseDto updateMember(Long id, MemberRequestDto memberRequestDto) {
        return memberToMemberResponseDto(memberDao.updateMember(id, memberRequestDtoToMember(memberRequestDto)));
    }

    @Override
    public List<BorrowedBookByMemberDto> getBorrowedBooksByMember(Long memberId) {
        return memberDao.getBorrowedBooksByMember(memberId);
    }

    //Dto Conversion
    public Member memberRequestDtoToMember(MemberRequestDto memberRequestDto) {
        Member member = new Member();
        member.setName(memberRequestDto.getName());
        member.setEmail(memberRequestDto.getEmail());
        member.setPassword(memberRequestDto.getPassword());
        return member;
    }

    public MemberResponseDto memberToMemberResponseDto(Member member) {
        MemberResponseDto memberResponseDto = new MemberResponseDto();
        memberResponseDto.setName(member.getName());
        memberResponseDto.setEmail(member.getEmail());
        List<Book> books = member.getBorrowedBooks();
        List<String> bookTitles = new ArrayList<>();
        for (Book book : books) {
            bookTitles.add(book.getTitle());
        }
        memberResponseDto.setBookTitles(bookTitles);
        return memberResponseDto;
    }
    public MemberRequestDto memberToMemberRequestDto(Member member) {
        MemberRequestDto memberRequestDto = new MemberRequestDto();
        memberRequestDto.setName(member.getName());
        memberRequestDto.setEmail(member.getEmail());
        memberRequestDto.setPassword(member.getPassword());
        return memberRequestDto;
    }

}
