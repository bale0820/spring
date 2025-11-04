package com.springboot.shoppy_fullstack_app.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
public class MemberDto {
    private String id;
    private String pwd;
    private String name;
    private String phone;
    private String email;

    public MemberDto() {}
    public MemberDto(String id, String pwd) {
        this.id = id;
        this.pwd = pwd;
    }

}
