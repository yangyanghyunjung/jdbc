package dev.parser;

import dev.exception.ParserException;

public interface Parser {
	public String parse(String filePath) throws ParserException;
}
