package com.spring.application.command;

import com.josephoconnell.html.HTMLInputFilter;
import com.spring.application.dto.BoardVO;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class BoardRegistCommand {
    private String title;
    private String writer;
    private String content;

    public BoardVO toBoardVO() {
        BoardVO boardVO = new BoardVO();
        boardVO.setTitle(HTMLInputFilter.htmlSpecialChars(this.title));
        boardVO.setWriter(this.writer);
        boardVO.setContent(this.content);

        return boardVO;
    }
}
