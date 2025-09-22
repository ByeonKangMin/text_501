package com.spring.application.service;

import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.application.dao.MenuDAO;
import com.spring.application.dto.MenuVO;

@Service
public class MenuServiceImpl implements MenuService{
    @Autowired
    MenuDAO menuDAO;

    @Override
    public MenuVO getMenuByMcode(String mCode) throws SQLException {
        MenuVO menu = menuDAO.selectMenuByMcode(mCode);
        return menu;
    }

    @Override
    public MenuVO getMenuByMname(String mName) throws SQLException {
        MenuVO menu = menuDAO.selectMenuByMname(mName);
        return menu;
    }

    @Override
    public List<MenuVO> getMenuList() throws SQLException {
        List<MenuVO> menuList = menuDAO.selectMainMenu();

        for(MenuVO main : menuList) {
            List<MenuVO> subMenuList = menuDAO.selectSubMenu(main.getMCode());

            main.setSubMenuList(subMenuList);
        }
        return menuList;
    }

    

}
