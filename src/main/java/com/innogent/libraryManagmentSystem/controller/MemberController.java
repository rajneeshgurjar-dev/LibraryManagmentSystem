package com.innogent.libraryManagmentSystem.controller;

import com.innogent.libraryManagmentSystem.dto.*;
import com.innogent.libraryManagmentSystem.entity.Book;
import com.innogent.libraryManagmentSystem.service.MemberService;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/member")
public class MemberController {
    @Autowired
    private MemberService memberService;

    @PostMapping("/save")
    public ResponseEntity<MemberRequestDto> create(@RequestBody MemberRequestDto memberRequestDto) {
        return new ResponseEntity<>(memberService.insertMember(memberRequestDto), HttpStatus.OK);
    }
    @GetMapping("/show")
    public ResponseEntity<List<MemberResponseDto>> showAll() {
        return new ResponseEntity<>(memberService.getAllMember(), HttpStatus.OK);
    }
    @GetMapping("/getById/{id}")
    public ResponseEntity<MemberResponseDto> getMemberById(@PathVariable("id") Long id){
        return new ResponseEntity<>(memberService.getMemberById(id), HttpStatus.OK);
    }
    @DeleteMapping("/delete")
    public ResponseEntity<MemberResponseDto> deleteMemberById(@RequestParam("id") Long id){
        return new ResponseEntity<>(memberService.deleteMember(id), HttpStatus.OK);
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<MemberResponseDto> update(@PathVariable("id")Long id,@RequestBody MemberRequestDto memberRequestDto){
        return new ResponseEntity<>(memberService.updateMember(id, memberRequestDto),HttpStatus.OK);
    }

    @GetMapping("/borrowed-books/{memberId}")
    public ResponseEntity<List<BorrowedBookByMemberDto>> getBorrowedBooks(@PathVariable Long memberId) {
        return new ResponseEntity<>(memberService.getBorrowedBooksByMember(memberId),HttpStatus.OK);
    }

}
