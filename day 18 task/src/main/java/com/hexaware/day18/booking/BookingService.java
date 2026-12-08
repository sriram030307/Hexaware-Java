package com.hexaware.day18.booking;
import java.util.*;import java.util.stream.Stream;
public class BookingService {
 private final BookingDao dao; private final PaymentGateway payment;
 public BookingService(BookingDao dao,PaymentGateway payment){this.dao=dao;this.payment=payment;}
 public Booking book(Booking b){
  if(b==null||b.seats()<1||b.amount()<=0)throw new IllegalArgumentException("Invalid booking");
  if(!payment.charge(b.customer(),b.amount()))throw new PaymentFailedException("Payment declined");
  return dao.save(b);
 }
 public Optional<Booking> find(String id){return dao.find(id);}
 public Stream<Booking> forCustomer(String customer){return dao.all().filter(b->b.customer().equalsIgnoreCase(customer));}
 public boolean seatsAvailable(int requested,int available){return requested>0&&available>=requested;}
}
