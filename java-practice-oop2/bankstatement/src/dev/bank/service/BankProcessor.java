package dev.bank.service;

import java.time.LocalDate;
import java.time.Month;
import java.util.List;

import dev.bank.model.BankTransaction;

/**
 * service - 해당 프로그램에서 가장 중요한 로직을 담고 있는 패키지
 */
public class BankProcessor {
  final private List<BankTransaction> bankTransactions;
  
  public BankProcessor(List<BankTransaction> bankTransactions) {
	super();
	this.bankTransactions = bankTransactions;
  }

// 전체 입출금 내역 조회
  public long calculateTotalAmount() {
    long total = 0L;

    for (BankTransaction bankTransaction : bankTransactions) {
      total += bankTransaction.getAmount(); // colmuns[2]보다 이해하기 쉬움
    }

    return total;
  }

  // 특정 월의 입출금 내역 조회
  public long calculateTotalInMonth(Month month) {
    long total = 0L;

    for (BankTransaction bankTransaction : bankTransactions) {
      LocalDate date = bankTransaction.getDate();
      if (date.getMonth() == month) {
        total += bankTransaction.getAmount();
      }
    }

    return total;
  }
}
