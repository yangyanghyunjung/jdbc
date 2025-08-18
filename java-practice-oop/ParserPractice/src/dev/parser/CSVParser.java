package dev.parser;

import java.nio.file.Path;
import java.nio.file.Paths;

public class CSVParser extends AbstractParser {

	@Override
	public boolean validateFileExtension(String fileExtension) {
		
		if (fileExtension.endsWith(".csv")) {
			return true;
		} else {
			System.out.println("지원하지 않는 파일 형식입니다.");
			return false;
		}
	}

}
