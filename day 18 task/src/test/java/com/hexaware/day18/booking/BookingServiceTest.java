package com.hexaware.day18.booking;
import org.junit.jupiter.api.*;import org.junit.jupiter.api.extension.ExtendWith;import org.mockito.*;import org.mockito.junit.jupiter.MockitoExtension;
import java.util.*;import java.util.stream.Stream;
import static org.junit.jupiter.api.Assertions.*;import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class)
class BookingServiceTest {
 @Mock BookingDao dao; @Mock PaymentGateway payment; @InjectMocks BookingService service;
 @Test void successfulBooking(){var b=new Booking("B1","Asha",2,1200);when(payment.charge("Asha",1200)).thenReturn(true);when(dao.save(b)).thenReturn(b);assertEquals(b,service.book(b));verify(payment).charge("Asha",1200);verify(dao).save(b);}
 @Test void paymentFailureStopsPersistence(){var b=new Booking("B2","Ravi",1,500);when(payment.charge("Ravi",500)).thenReturn(false);assertThrows(PaymentFailedException.class,()->service.book(b));verify(dao,never()).save(any());}
 @Test void databaseFailurePropagates(){var b=new Booking("B3","Meena",1,500);when(payment.charge("Meena",500)).thenReturn(true);when(dao.save(b)).thenThrow(new IllegalStateException("DB down"));assertThrows(IllegalStateException.class,()->service.book(b));}
 @Test void capturesSavedBooking(){var b=new Booking("B4","Asha",1,250);when(payment.charge(anyString(),anyDouble())).thenReturn(true);when(dao.save(any())).thenAnswer(x->x.getArgument(0));service.book(b);ArgumentCaptor<Booking> cap=ArgumentCaptor.forClass(Booking.class);verify(dao,times(1)).save(cap.capture());assertEquals("B4",cap.getValue().id());}
 @Test void optionalLookup(){var b=new Booking("B5","Asha",1,250);when(dao.find("B5")).thenReturn(Optional.of(b));assertTrue(service.find("B5").isPresent());}
 @Test void streamFilter(){when(dao.all()).thenReturn(Stream.of(new Booking("1","Asha",1,100),new Booking("2","Ravi",1,100)));assertEquals(1,service.forCustomer("asha").count());}
 @ParameterizedTest @org.junit.jupiter.params.provider.CsvSource({"1,1,true","2,1,false","0,4,false","2,3,true"})
 void seatRule(int requested,int available,boolean expected){assertEquals(expected,service.seatsAvailable(requested,available));}
 @Test void invalidBookingRejected(){assertThrows(IllegalArgumentException.class,()->service.book(new Booking("x","A",0,20)));verifyNoInteractions(payment,dao);}
}
