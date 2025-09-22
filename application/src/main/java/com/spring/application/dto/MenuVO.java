package com.spring.application.dto;

import java.util.List;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class MenuVO {

    private String mCode; // 메뉴 코드
    private String mName; // 메뉴 이름
    private String mUrl; // 메뉴 url
    private String mIcon; // 메뉴 아이콘
    private String jText; // javaScriot
    private String upCode; // 상위메뉴 코드
    private int mLevel; // 메뉴 레벨
    private int isNav;

    private List<MenuVO> subMenuList;

}
