package dev.parser;

public class JSONParser extends AbstractParser {

	@Override
	public boolean validateFileExtension(String fileExtension) {
		if (fileExtension.endsWith(".json")) {
			return true;
		} else {
			System.out.println("지원하지 않는 파일 형식입니다.");
			return false;
		}
	}

}
