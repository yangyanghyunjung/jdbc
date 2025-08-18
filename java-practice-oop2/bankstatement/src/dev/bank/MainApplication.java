package dev.bank;

import java.io.Console;

public class MainApplication {

	public static void main(String[] args) {
		
		// 실행
		String fileName = args[0];
		System.out.println(fileName);
		BankStatementAnalyzerWithJar.analyze(fileName);

	}

}
