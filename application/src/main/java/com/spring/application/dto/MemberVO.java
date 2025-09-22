package com.spring.application.dto;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class MemberVO {
    private String id; // 아이디
    private String pwd; // 비밀번호
    private String email; // 이메일
    private String picture; // 사진
    private int enabled; // 0퇴사 1재직 2휴직
    private Date regDate; // 입사일
    private String phone; // 휴대전화
    private String name="---"; // 이름
    private String register; // 등록자
    private String address; // 주소
    private String authorities; // 권한    
}
