package dev.parser;

import dev.exception.ParserException;

public abstract class AbstractParser implements Parser {

	@Override
	public String parse(String filePath) throws ParserException {
		
		
		
		return null;
	}
	
	public abstract boolean validateFileExtension(String fileExtension);

}
