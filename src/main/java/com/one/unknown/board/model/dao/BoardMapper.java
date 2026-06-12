package com.one.unknown.board.model.dao;

import org.apache.ibatis.annotations.Mapper;

import com.one.unknown.board.model.vo.Board;

@Mapper
public interface BoardMapper {
	int saveBoard(Board board);

}
