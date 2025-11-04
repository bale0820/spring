package com.springboot.shoppy_fullstack_app.repository;

import com.springboot.shoppy_fullstack_app.dto.MemberDto;
import com.springboot.shoppy_fullstack_app.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MemberRepository{
    Optional<MemberDto> findByMember(String id);
    String login(String id);
    int save(MemberDto member);
    Long findById(String id);
}
