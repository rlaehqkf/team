package com.one.unknown.board.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.one.unknown.api.model.vo.ApiResponse;
import com.one.unknown.board.model.dto.BoardDto;
import com.one.unknown.board.model.service.BoardService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RequiredArgsConstructor
@RequestMapping("/api/boards")
@RestController
@Slf4j
public class BoardController {
	private final BoardService boardService;
	
	@PostMapping
	public ResponseEntity<ApiResponse<Void>> saveBoard(@RequestPart BoardDto board, @RequestParam(name="files", required=false) List<MultipartFile> files) {
		boardService.saveBoard(board, files);
		System.out.println("33333333");
		return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.created(null));
	}
}
