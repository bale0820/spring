package com.springboot.shoppy_fullstack_app.jpaRepository;

import com.springboot.shoppy_fullstack_app.dto.MemberDto;
import com.springboot.shoppy_fullstack_app.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface JpaMemberRepository extends JpaRepository<Member, String> {
//    Member save(Member member);
//    Long countById(String id);

//    Optional<MemberDto> findByMemberDto(String id);

//    @Query("SELECT id, m.username, m.email) FROM Member m WHERE m.id = :id")
    @Query("select new com.springboot.shoppy_fullstack_app.dto.MemberDto(m.id, m.pwd) " +
            " from Member m where m.id = :id")
    Optional<MemberDto> findMemberDtoById(@Param("id") String id);

    @Query("SELECT COUNT(m) FROM Member m WHERE m.id = :id")
    Long countByMemberId(@Param("id") String id);

    // 💡 JpaRepository를 상속했으므로, save(), findById(), findAll() 등의
    // 기본 메서드는 자동으로 제공됩니다. 이 내부에 별도로 선언할 필요가 없습니다.

    // 필요하다면, 여기에 쿼리 메서드를 추가합니다.
    // 예: List<Member> findByName(String name);

//    단순한 조회/카운트/존재여부 → 네이밍 규칙 기반(메서드 이름 기반) 이 실무에서 더 많이 쓰이고, 더 효율적입니다.
//
//    조인, 복잡한 조건, 튜닝이 필요한 쿼리 → @Query 를 더 많이 씁니다.
//
//    성능(실행 속도) 자체는 “둘 중 뭐가 더 빠르다” 라기보다는 작성 방식 차이 + 유지보수성 차이에 가깝습니다.
}
