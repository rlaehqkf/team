package com.one.unknown.board.model.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class BoardDto {
	private Long boardNo;
	private String refUser;
	private String boardTitle;
	private String boardContent;
	private String password;
}
