package parsertest;

import service.cloud.CSVParser;

public class Main {

	public static void main(String[] args) {
		// CSVParser
		
		CSVParser csvParser = new CSVParser();
		csvParser.parse("bank-data.csv");

	}

}
