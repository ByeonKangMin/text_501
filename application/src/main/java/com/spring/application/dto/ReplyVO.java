package com.spring.application.dto;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class ReplyVO {
    private int rno;
    private int bno;
    private String replyer;
    private String replyText;
    private Date regDate;

    @JsonFormat(pattern = "yyyy-MM-dd", shape =  JsonFormat.Shape.STRING)
    public Date getRegDate(){
        return this.regDate;
    }



    // getTime(형태로 변환) : javascript쪽에서 Date()로 변환하기 위해
    // public long getRegDate() {
    //     return this.regDate.getTime();
    // }

}
