package com.one.unknown.file.model.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class FileService {
	private final Path fileLocation;
	
	public FileService() {
		this.fileLocation = Paths.get("uploads").toAbsolutePath().normalize();
	}

	public String store(MultipartFile file) {
		String changeName = renameFile(file.getOriginalFilename());
		
		
		Path targetLocation = this.fileLocation.resolve(changeName);
		
		try {
			Files.copy(file.getInputStream(),
					   targetLocation,
					   StandardCopyOption.REPLACE_EXISTING);
			
			return "http://localhost/uploads/" + changeName;
		} catch (IOException e) {
			e.printStackTrace();
			throw new RuntimeException("이상한 파일쓰~~");
		}
	}
	
	private String renameFile(String originName) {
		StringBuilder sb = new StringBuilder();
		sb.append("one_");
		sb.append(new SimpleDateFormat("yyyyMMddmmss").format(new Date()));
		sb.append("_");
		sb.append((int)(Math.random() * 900) + 100);
		sb.append(originName.substring(originName.lastIndexOf(".")));
		return sb.toString();
	}

}
