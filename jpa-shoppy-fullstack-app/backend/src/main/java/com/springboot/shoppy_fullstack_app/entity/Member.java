package com.springboot.shoppy_fullstack_app.entity;

import com.springboot.shoppy_fullstack_app.dto.MemberDto;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name="member")
@Setter
@Getter
public class Member {
    @Id
    @Column(name="id", length=50)
    private String id;

    @Column(name="pwd", length=100, nullable = false)
    private String pwd;

    @Column(name="name", length=20, nullable = false)
    private String name;

    @Column(name="phone", length=13)
    private String phone;

    @Column(name="email", length=50, nullable = false)
    private String email;

    @Column(name="mdate")
    private LocalDate mdate; // Java 8의 날짜/시간 타입 (Date 타입에 권장)

    // ✨ JPA 사용을 위해 기본 생성자는 필수!!
    protected Member() {}

    public Member(MemberDto memberDto) {
        this.id = memberDto.getId();
        this.pwd = memberDto.getPwd();
        this.name = memberDto.getName();
        this.phone = memberDto.getPhone();
        this.email = memberDto.getEmail();
        this.mdate = LocalDate.now();
    }

    // ✨ 생성자 (데이터 초기화용)
    public Member(String id, String pwd, String name, String phone, String email) {
        this.id = id;
        this.pwd = pwd;
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.mdate = LocalDate.now(); // mdate는 생성 시점의 날짜로 초기화 예시
    }
}
