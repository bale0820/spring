package com.springboot.shoppy_fullstack_app.service;

import com.springboot.shoppy_fullstack_app.dto.MemberDto;
import com.springboot.shoppy_fullstack_app.entity.Member;
import com.springboot.shoppy_fullstack_app.jpaRepository.JpaMemberRepository;
import com.springboot.shoppy_fullstack_app.repository.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional  //: DB가 auto-commit 모드이면 생략가능, JPA 연동시 반드시 추가!
public class MemberServiceImpl implements MemberService{
    private final MemberRepository memberRepository;
    private final JpaMemberRepository jpaMemberRepository;
    private final PasswordEncoder passwordEncoder;

    @Autowired  //생성자 주입
    public MemberServiceImpl(MemberRepository memberRepository,
                             PasswordEncoder passwordEncoder,
                             JpaMemberRepository jpaMemberRepository) {
        this.memberRepository = memberRepository;
        this.passwordEncoder = passwordEncoder;
        this.jpaMemberRepository = jpaMemberRepository;
    }

    @Override
    public boolean login(MemberDto member) {
        String encodePwd = memberRepository.login(member.getId());
        boolean result = passwordEncoder.matches(member.getPwd(), encodePwd);
        
        return result;
    }

    @Override
    public int signup(MemberDto member){
        int result = 0;
        //패스워드 인코딩
        String encodePwd = passwordEncoder.encode(member.getPwd());  //UUID 타입으로 생성됨
        member.setPwd(encodePwd);
//        System.out.println("encodePwd ==>> " + encodePwd);
        //엔티티 객체 생성
        Member entity = new Member(member);
        Member saveMember = jpaMemberRepository.save(entity);
        System.out.println("saveMember ==>>>" + saveMember);
        if(saveMember != null) result = 1;

        return result;
//        return memberRepository.save(member);
    }

    @Override
    public boolean idCheck(String id) {
        boolean result = true;
        Long count = jpaMemberRepository.countByMemberId(id);
//        Long count = memberRepository.findById(id);
        System.out.println("countByMemberId ================>>> " + count);
        if(count == 0) result = false;
        return result;
    }

}
