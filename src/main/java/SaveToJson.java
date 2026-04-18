import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class SaveToJson {
    private static final ObjectMapper objectMapper = new ObjectMapper();
    public static void saveToJsonRooms(List<Room> hotelRooms) {
        try{
            objectMapper.writeValue(new File("rooms.json"), hotelRooms);
        }catch (Exception e){
            System.out.println("Error: "+e.getMessage());
        }
    }

    public static void saveToJsonBookings(String fileName, List<Booking> hotelBookings){
        try{
            objectMapper.writeValue(new File("bookings"), hotelBookings);
        }catch (Exception e){
            System.out.println("Error: "+e.getMessage());
        }
    }

    public static List<Room> readRooms() {
        try {
            File file = new File("rooms.json");
            if (!file.exists()) return new ArrayList<>();
            return objectMapper.readValue(file, new TypeReference<List<Room>>() {});
        } catch (Exception e) {
            System.out.println("Error loading rooms: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public static List<Booking> readBookings() {
        try {
            File file = new File("bookings.json");
            if (!file.exists()) return new ArrayList<>();
            return objectMapper.readValue(file, new TypeReference<List<Booking>>() {});
        } catch (Exception e) {
            System.out.println("Error loading bookings: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}
