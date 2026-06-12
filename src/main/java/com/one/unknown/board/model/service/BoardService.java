package com.one.unknown.board.model.service;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.one.unknown.board.model.dao.BoardMapper;
import com.one.unknown.board.model.dto.BoardDto;
import com.one.unknown.board.model.vo.Board;
import com.one.unknown.exception.DatabaseOperationException;
import com.one.unknown.file.model.FileMapper;
import com.one.unknown.file.model.dto.FileDto;
import com.one.unknown.file.model.service.FileService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BoardService {
	private final BoardMapper boardMapper;
	private final PasswordEncoder passwordEncoder;
	private final FileService fileService;
	private final FileMapper fileMapper;
	
	@Transactional
	public void saveBoard(BoardDto board, List<MultipartFile> files) {
		Board b = Board.builder()
				       .boardTitle(board.getBoardTitle())
				       .boardContent(board.getBoardContent())
				       .refUser(board.getRefUser())
				       .passwrod(passwordEncoder.encode(board.getPassword()))
				       .build();
		int result = boardMapper.saveBoard(b);
		
		if(result != 0) {
			throw new DatabaseOperationException("게시글 작성 실패하였습니다. 잠시 후에 다시 시도해주세요.");
		}
		
		if(files.get(0).getOriginalFilename() != null || files.size() > 0) {
			for(int i = 1; i < files.size()+1; i++) {
				String url = fileService.store(files.get(i));
				FileDto file = FileDto.builder()
									  .refBno(b.getBoardNo())
									  .fileUrl(url)
									  .fileOrder(i)
									  .build();
				fileMapper.saveFile(file);
			}
		}
		
	}

}
