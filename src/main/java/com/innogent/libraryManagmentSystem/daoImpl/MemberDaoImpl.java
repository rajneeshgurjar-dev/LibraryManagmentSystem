package com.innogent.libraryManagmentSystem.daoImpl;

import com.innogent.libraryManagmentSystem.dao.MemberDao;
import com.innogent.libraryManagmentSystem.dto.BorrowBookResponseDto;
import com.innogent.libraryManagmentSystem.dto.BorrowedBookByMemberDto;
import com.innogent.libraryManagmentSystem.entity.Book;
import com.innogent.libraryManagmentSystem.entity.Member;
import com.innogent.libraryManagmentSystem.repository.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MemberDaoImpl implements MemberDao {
    @Autowired
    private MemberRepository memberRepository;

    @Override
    public Member insertMember(Member member) {
        return memberRepository.save(member);
    }

    @Override
    public List<Member> getAllMember() {
        return memberRepository.findAll();
    }

    @Override
    public Member getMemberById(Long id) {
        return memberRepository.findById(id).get();
    }

    @Override
    public Member deleteMember(Long id) {
        Member member = memberRepository.findById(id).get();
        memberRepository.delete(member);
        return member;
    }

    @Override
    public Member updateMember(Long id, Member member) {
        Member member1 = memberRepository.findById(id).get();
        if(member1 != null){
            if(member1.getName() != null){
                member1.setName(member1.getName());
            }
            if(member1.getEmail() != null){
                member1.setEmail(member1.getEmail());
            }
            if(member1.getPassword() != null){
                member1.setPassword(member1.getPassword());
            }
            memberRepository.save(member1);
        }
        return member;
    }

    @Override
    public List<BorrowedBookByMemberDto> getBorrowedBooksByMember(Long memberId) {
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new RuntimeException("Member not found"));
        List<Book> books= member.getBorrowedBooks();
        List<BorrowedBookByMemberDto>  borrowedBookByMemberDtos = new ArrayList<>();
        for( Book book:books){
            BorrowedBookByMemberDto borrowedBookByMemberDto = new BorrowedBookByMemberDto();
            borrowedBookByMemberDto.setBookTitle(book.getTitle());
            borrowedBookByMemberDto.setBookAuthor(book.getAuthor().getName());
            borrowedBookByMemberDtos.add(borrowedBookByMemberDto);
        }
        return  borrowedBookByMemberDtos;
    }
}
