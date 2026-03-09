package com.practice.service;

import com.practice.model.Room;
import com.practice.dto.SearchRequest;
import com.practice.dto.SpaceRegistrationRequest;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class RoomService {
    private List<Room> rooms;
    private Long nextRoomId = 9L;

    public RoomService() {
        initializeDummyData();
    }

    private void initializeDummyData() {
        rooms = Arrays.asList(
            new Room(1L, "Downtown Meeting Room A", "Downtown", "Modern meeting space with high-speed WiFi",
                    6, 45.0, 4.5, 28, Arrays.asList("WiFi", "Projector", "Whiteboard", "Coffee"),
                    "https://via.placeholder.com/300x200?text=Meeting+Room+A"),
            new Room(2L, "Uptown Office Suite", "Uptown", "Executive office with window views",
                    8, 65.0, 4.8, 42, Arrays.asList("WiFi", "Conference Phone", "Private", "Kitchen"),
                    "https://via.placeholder.com/300x200?text=Office+Suite"),
            new Room(3L, "Creative Space B", "Downtown", "Open collaborative space for workshops",
                    12, 35.0, 4.3, 19, Arrays.asList("WiFi", "Whiteboard", "Standing Desks", "Parking"),
                    "https://via.placeholder.com/300x200?text=Creative+Space"),
            new Room(4L, "Small Board Room", "Midtown", "Intimate boardroom for executive meetings",
                    4, 55.0, 4.6, 35, Arrays.asList("WiFi", "Projector", "Coffee", "Private"),
                    "https://via.placeholder.com/300x200?text=Board+Room"),
            new Room(5L, "Training Hall", "Uptown", "Large training facility with multiple breakout areas",
                    20, 40.0, 4.2, 15, Arrays.asList("WiFi", "Projector", "Breakout Rooms", "Catering Available"),
                    "https://via.placeholder.com/300x200?text=Training+Hall"),
            new Room(6L, "Coworking Desk Solo", "Downtown", "Private desk in shared workspace",
                    1, 15.0, 4.7, 52, Arrays.asList("WiFi", "Printer", "Shared Kitchen"),
                    "https://via.placeholder.com/300x200?text=Coworking+Desk"),
            new Room(7L, "Team Collaboration Zone", "Midtown", "Open space for team projects",
                    10, 50.0, 4.4, 22, Arrays.asList("WiFi", "Video Conferencing", "Whiteboard", "Snacks"),
                    "https://via.placeholder.com/300x200?text=Team+Zone"),
            new Room(8L, "Premium Corner Office", "Uptown", "Luxury office with city views",
                    2, 85.0, 4.9, 18, Arrays.asList("WiFi", "Private", "Premium Furniture", "Coffee"),
                    "https://via.placeholder.com/300x200?text=Premium+Office")
        );
    }

    public List<Room> searchRooms(SearchRequest request) {
        return rooms.stream()
            .filter(room -> matchesLocation(room, request.getLocation()))
            .filter(room -> matchesCapacity(room, request.getMinCapacity()))
            .filter(room -> matchesPrice(room, request.getMinPrice(), request.getMaxPrice()))
            .filter(room -> matchesRating(room, request.getMinRating()))
            .filter(room -> matchesAmenities(room, request.getAmenities()))
            .sorted((r1, r2) -> sortRooms(r1, r2, request.getSortBy(), request.getSortOrder()))
            .collect(Collectors.toList());
    }

    private boolean matchesLocation(Room room, String location) {
        if (location == null || location.trim().isEmpty()) {
            return true;
        }
        return room.getLocation().toLowerCase().contains(location.toLowerCase());
    }

    private boolean matchesCapacity(Room room, Integer minCapacity) {
        if (minCapacity == null || minCapacity == 0) {
            return true;
        }
        return room.getCapacity() >= minCapacity;
    }

    private boolean matchesPrice(Room room, Double minPrice, Double maxPrice) {
        if (minPrice != null && room.getPricePerHour() < minPrice) {
            return false;
        }
        if (maxPrice != null && room.getPricePerHour() > maxPrice) {
            return false;
        }
        return true;
    }

    private boolean matchesRating(Room room, Double minRating) {
        if (minRating == null || minRating == 0) {
            return true;
        }
        return room.getRating() >= minRating;
    }

    private boolean matchesAmenities(Room room, List<String> amenities) {
        if (amenities == null || amenities.isEmpty()) {
            return true;
        }
        Set<String> roomAmenities = new HashSet<>(room.getAmenities());
        return amenities.stream().allMatch(roomAmenities::contains);
    }

    private int sortRooms(Room r1, Room r2, String sortBy, String sortOrder) {
        int comparison = 0;

        if ("price".equalsIgnoreCase(sortBy)) {
            comparison = r1.getPricePerHour().compareTo(r2.getPricePerHour());
        } else if ("rating".equalsIgnoreCase(sortBy)) {
            comparison = r2.getRating().compareTo(r1.getRating()); // descending by default
        } else if ("capacity".equalsIgnoreCase(sortBy)) {
            comparison = r1.getCapacity().compareTo(r2.getCapacity());
        }

        if ("desc".equalsIgnoreCase(sortOrder)) {
            comparison = -comparison;
        }

        return comparison;
    }

    public Room getRoomById(Long id) {
        return rooms.stream()
            .filter(room -> room.getId().equals(id))
            .findFirst()
            .orElse(null);
    }

    public List<Room> getAllRooms() {
        return new ArrayList<>(rooms);
    }

    public Room registerSpace(SpaceRegistrationRequest request) {
        Room newRoom = new Room(
            nextRoomId++,
            request.getSpaceName(),
            request.getLocation(),
            request.getDescription(),
            request.getCapacity(),
            request.getPricePerHour(),
            5.0, // New spaces start with 5.0 rating
            0,   // No reviews initially
            request.getAmenities() != null ? request.getAmenities() : new ArrayList<>(),
            request.getImageUrl() != null ? request.getImageUrl() : "https://via.placeholder.com/300x200?text=" + request.getSpaceName().replace(" ", "+")
        );
        rooms.add(newRoom);
        return newRoom;
    }
}
