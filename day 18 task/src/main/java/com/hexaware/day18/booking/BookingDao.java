package com.hexaware.day18.booking;
import java.util.*;import java.util.stream.Stream;
public interface BookingDao { Optional<Booking> find(String id); Booking save(Booking booking); Stream<Booking> all(); }
