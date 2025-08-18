package dev.bank;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.Month;
import java.time.format.DateTimeFormatter;
import java.util.List;

import dev.bank.model.BankTransaction;
import dev.bank.parser.BankDataCSVParser;
import dev.bank.parser.BankDataParser;
import dev.bank.parser.BankDataTSVParser;
import dev.bank.service.BankProcessor;
public class BankStatementAnalyzer {
  
  private static final String RESOURCES = "resources/";

  public static void main(String[] args) {
	  String fileExtention = args[0];
	  System.out.println(fileExtention);
	  Path path = Paths.get(RESOURCES + "bank-data.txt");
	  BankDataParser parser;
	  
	  switch (fileExtention) {
		case "txt": 
			path = Paths.get(RESOURCES + "bank-data.txt");
			parser = new BankDataTSVParser();
			break;
		case "csv": 
			path = Paths.get(RESOURCES + "bank-data.csv");
			parser = new BankDataCSVParser();
			break;
		
		default:
			throw new IllegalArgumentException("Unexpected value: " + fileExtention);
	  }
	  
	  
    // 1. 입출금 내역 파일 읽어들이기
      System.out.println(path);
      
      try {
        List<String> lines = Files.readAllLines(path);
        
        if (lines.isEmpty()) { // 입출금 내역 데이터가 비어있을 경우, ex) empty-bank-data.csv
          System.out.println("입출금 내역이 존재하지 않습니다.");
          return; // main()를 종료
        }

        // 2. 전체 입출금 내역 조회
//        BankDataCSVParser csvParser = new BankDataCSVParser();
//        BankDataParser parser = new BankDataCSVParser();
        List<BankTransaction> bankTransactions = parser.parse(lines); // lines 객체를 전달
        
        BankProcessor bankProcessor = new BankProcessor(bankTransactions);
        
        // 3. 콘솔로 입출금 내역 결과 출력
        String result = String.format("총 입출금액은 %d원 입니다", bankProcessor.calculateTotalAmount());
        System.out.println(result);
        
        String resultForMonth 
          = String.format("2월의 입출금액은 %d원 입니다.", bankProcessor.calculateTotalInMonth(Month.FEBRUARY));
        System.out.println(resultForMonth);
        
      } catch (IOException e) {
        System.out.println("입출금 파일 내역이 존재하지 않습니다.");
      }
  }


}
