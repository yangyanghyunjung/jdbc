package dev.syntax;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.Collections;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import dev.syntax.data.BookingDAO;
import dev.syntax.model.Room;
import dev.syntax.service.BookingService;
import dev.syntax.service.MailSender;
import dev.syntax.service.PaymentService;
import dev.syntax.service.RoomService;

class Test04 {
  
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
  @DisplayName("Room 1이 5실을 반환하면 예약 가능한 방은 5개이며, 0실일 경우, 예약 가능한 방은 0이다.")
  void should_CountAvailablePlaces() {
    // Given
    when(this.roomServiceMock.getAvailableRooms())
    .thenReturn(Collections.singletonList(new Room("Room 1", 5)))
    .thenReturn(Collections.emptyList()); // thenReturn을 체이닝
    
    int expectedFirstCall = 5;
    int expectedSecondCall = 0;
    
    // When
    int actualFirst = bookingService.getAvailablePlaceCount();
    int actualSecond = bookingService.getAvailablePlaceCount();
    
    // Then
      // 둘 다 성공했는지 확인하고 싶다, 하나라도 실패하면 같이 확인하고 싶을 때
    assertAll(() -> assertEquals(expectedFirstCall, actualFirst),
          () -> assertEquals(expectedSecondCall, actualSecond));
  }
  

}








