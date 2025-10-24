package com.innogent.libraryManagmentSystem.repository;

import com.innogent.libraryManagmentSystem.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;


public interface MemberRepository extends JpaRepository<Member, Long> {
}
