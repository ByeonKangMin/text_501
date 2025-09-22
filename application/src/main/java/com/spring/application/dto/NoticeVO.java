package com.spring.application.dto;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class NoticeVO {
    private int nno; // 게시판번호
    private String title = ""; // 제목
    private String writer; // 작성자(회원)
    private String content = ""; // 내용 (html)
    private int viewcnt =0; // 조회수
    private Date regDate;
}
