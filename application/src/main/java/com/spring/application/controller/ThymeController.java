package com.spring.application.controller;

import java.util.Date;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.spring.application.dto.NoticeVO;


@Controller
@RequestMapping("/thyme")
public class ThymeController {

    @GetMapping("/test")
    public String getMethodName(Model model) {
        String url = "thyme/test";

        NoticeVO notice = new NoticeVO();
        notice.setContent("내용용");
        notice.setNno(801);
        notice.setRegDate(new Date());
        notice.setTitle("제목이용");
        notice.setViewcnt(11);
        notice.setWriter("세용");

        model.addAttribute("notice", notice);
        model.addAttribute("str","빅쵸시용샬닌");
        return url;
    }
    

}
