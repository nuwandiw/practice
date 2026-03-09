package com.practice.service;

import com.practice.model.TimeSlot;
import com.practice.model.Booking;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class CalendarService {
    private List<Booking> bookings = Collections.synchronizedList(new ArrayList<>());
    private Long nextBookingId = 1L;

    public CalendarService() {
        addDummyBookings();
    }

    public List<TimeSlot> getCalendarForDate(Long roomId, LocalDate date) {
        List<TimeSlot> slots = new ArrayList<>();

        // Generate hourly slots for the entire day (0:00 to 23:00)
        for (int hour = 0; hour < 24; hour++) {
            LocalDateTime startTime = LocalDateTime.of(date, LocalTime.of(hour, 0));
            LocalDateTime endTime = startTime.plusHours(1);

            // Check if this slot is booked
            Booking booking = findBookingForSlot(roomId, startTime, endTime);

            TimeSlot slot = new TimeSlot(
                startTime,
                endTime,
                booking != null,
                booking != null ? booking.getBookerName() : null,
                booking != null ? booking.getId() : null
            );

            slots.add(slot);
        }

        return slots;
    }

    public Booking createBooking(Long roomId, String bookerName, String bookerEmail, LocalDateTime startTime, LocalDateTime endTime, Double pricePerHour) {
        // Check if slots are available
        if (!areSlotsAvailable(roomId, startTime, endTime)) {
            return null;
        }

        // Calculate duration and total price
        long durationHours = java.time.temporal.ChronoUnit.HOURS.between(startTime, endTime);
        Double totalPrice = pricePerHour * durationHours;

        Booking booking = new Booking(
            nextBookingId++,
            roomId,
            bookerName,
            bookerEmail,
            startTime,
            endTime,
            totalPrice,
            "CONFIRMED"
        );

        bookings.add(booking);
        return booking;
    }

    public boolean areSlotsAvailable(Long roomId, LocalDateTime startTime, LocalDateTime endTime) {
        return bookings.stream()
            .filter(b -> b.getRoomId().equals(roomId) && "CONFIRMED".equals(b.getStatus()))
            .noneMatch(b -> hasConflict(b, startTime, endTime));
    }

    public List<Booking> getBookingsForRoom(Long roomId) {
        return bookings.stream()
            .filter(b -> b.getRoomId().equals(roomId))
            .collect(Collectors.toList());
    }

    public Booking getBookingById(Long bookingId) {
        return bookings.stream()
            .filter(b -> b.getId().equals(bookingId))
            .findFirst()
            .orElse(null);
    }

    public boolean cancelBooking(Long bookingId) {
        Booking booking = getBookingById(bookingId);
        if (booking != null) {
            booking.setStatus("CANCELLED");
            return true;
        }
        return false;
    }

    private Booking findBookingForSlot(Long roomId, LocalDateTime startTime, LocalDateTime endTime) {
        return bookings.stream()
            .filter(b -> b.getRoomId().equals(roomId) && "CONFIRMED".equals(b.getStatus()))
            .filter(b -> hasConflict(b, startTime, endTime))
            .findFirst()
            .orElse(null);
    }

    private boolean hasConflict(Booking booking, LocalDateTime startTime, LocalDateTime endTime) {
        return !booking.getEndTime().isBefore(startTime) && !booking.getStartTime().isAfter(endTime);
    }

    public void addDummyBookings() {
        LocalDate today = LocalDate.now();

        // Add some dummy bookings for demonstration
        bookings.add(new Booking(
            nextBookingId++,
            1L,
            "John Smith",
            "john@example.com",
            LocalDateTime.of(today, LocalTime.of(9, 0)),
            LocalDateTime.of(today, LocalTime.of(11, 0)),
            90.0,
            "CONFIRMED"
        ));

        bookings.add(new Booking(
            nextBookingId++,
            1L,
            "Jane Doe",
            "jane@example.com",
            LocalDateTime.of(today, LocalTime.of(14, 0)),
            LocalDateTime.of(today, LocalTime.of(16, 0)),
            90.0,
            "CONFIRMED"
        ));

        bookings.add(new Booking(
            nextBookingId++,
            2L,
            "Bob Wilson",
            "bob@example.com",
            LocalDateTime.of(today, LocalTime.of(10, 0)),
            LocalDateTime.of(today, LocalTime.of(12, 0)),
            130.0,
            "CONFIRMED"
        ));

        // Add bookings for tomorrow
        LocalDate tomorrow = today.plusDays(1);
        bookings.add(new Booking(
            nextBookingId++,
            1L,
            "Alice Johnson",
            "alice@example.com",
            LocalDateTime.of(tomorrow, LocalTime.of(8, 0)),
            LocalDateTime.of(tomorrow, LocalTime.of(10, 0)),
            90.0,
            "CONFIRMED"
        ));
    }
}
