package dev.syntax;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.time.Month;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

import dev.syntax.data.BookingDAO;
import dev.syntax.data.BookingRequest;
import dev.syntax.service.BookingService;
import dev.syntax.service.MailSender;
import dev.syntax.service.PaymentService;
import dev.syntax.service.RoomService;

class Test07 {
  
  private BookingService bookingService;
  private PaymentService paymentServiceMock;
  private RoomService roomServiceMock;
  private BookingDAO bookingDAOMock;
  private MailSender mailSenderMock;

  
  @BeforeEach
  void setup() {
    this.paymentServiceMock = mock(PaymentService.class);
    this.roomServiceMock = mock(RoomService.class);
    this.bookingDAOMock = mock(BookingDAO.class);
    this.mailSenderMock = mock(MailSender.class);
        
    this.bookingService 
      = new BookingService(paymentServiceMock, roomServiceMock, bookingDAOMock, mailSenderMock);
    
  }
  
  
  @Test
  @DisplayName("cancelBooking(String id)를 호출하면 RoomService의 roomAvailability 값이 false가 된다")
  void should_cancelBooking() {
	// Given    
	  // mock data
	    BookingRequest bookingRequest = BookingRequest.builder()
	          .userId("1")
	          .dateFrom(LocalDate.of(2025, Month.JANUARY, 1))
	          .dateTo(LocalDate.of(2025, Month.JANUARY, 5))
	          .guestCount(2)
	          .prepaid(false)
	          .build();
	    
	    
	  
	  
  }
  
}








