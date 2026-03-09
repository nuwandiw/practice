package com.practice.controller;

import com.practice.model.Room;
import com.practice.model.TimeSlot;
import com.practice.model.Booking;
import com.practice.dto.SearchRequest;
import com.practice.dto.SpaceRegistrationRequest;
import com.practice.dto.SpaceRegistrationResponse;
import com.practice.dto.CalendarRequest;
import com.practice.dto.BookingRequest;
import com.practice.service.RoomService;
import com.practice.service.CalendarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/rooms")
@CrossOrigin(origins = "*")
public class RoomController {

    @Autowired
    private RoomService roomService;

    @Autowired
    private CalendarService calendarService;

    @PostMapping("/search")
    public List<Room> searchRooms(@RequestBody SearchRequest request) {
        return roomService.searchRooms(request);
    }

    @GetMapping("/{id}")
    public Room getRoomById(@PathVariable Long id) {
        return roomService.getRoomById(id);
    }

    @GetMapping
    public List<Room> getAllRooms() {
        return roomService.getAllRooms();
    }

    @GetMapping("/locations")
    public List<String> getAvailableLocations() {
        return Arrays.asList("Downtown", "Uptown", "Midtown");
    }

    @GetMapping("/amenities")
    public List<String> getAvailableAmenities() {
        return Arrays.asList("WiFi", "Projector", "Whiteboard", "Coffee", "Conference Phone",
                           "Private", "Kitchen", "Standing Desks", "Parking", "Video Conferencing",
                           "Breakout Rooms", "Catering Available", "Printer", "Shared Kitchen",
                           "Snacks", "Premium Furniture");
    }

    @PostMapping("/register")
    public SpaceRegistrationResponse registerSpace(@RequestBody SpaceRegistrationRequest request) {
        try {
            Room registeredSpace = roomService.registerSpace(request);
            return new SpaceRegistrationResponse(
                true,
                "Space registered successfully!",
                registeredSpace.getId()
            );
        } catch (Exception e) {
            return new SpaceRegistrationResponse(
                false,
                "Error registering space: " + e.getMessage(),
                null
            );
        }
    }

    @PostMapping("/calendar")
    public List<TimeSlot> getCalendar(@RequestBody CalendarRequest request) {
        return calendarService.getCalendarForDate(request.getRoomId(), request.getDate());
    }

    @PostMapping("/book")
    public Booking createBooking(@RequestBody BookingRequest request) {
        Room room = roomService.getRoomById(request.getRoomId());
        if (room == null) {
            return null;
        }

        Booking booking = calendarService.createBooking(
            request.getRoomId(),
            request.getBookerName(),
            request.getBookerEmail(),
            request.getStartTime(),
            request.getEndTime(),
            room.getPricePerHour()
        );

        return booking;
    }

    @GetMapping("/bookings/{roomId}")
    public List<Booking> getBookingsForRoom(@PathVariable Long roomId) {
        return calendarService.getBookingsForRoom(roomId);
    }

    @DeleteMapping("/bookings/{bookingId}")
    public boolean cancelBooking(@PathVariable Long bookingId) {
        return calendarService.cancelBooking(bookingId);
    }
}
