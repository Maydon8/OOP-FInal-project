import java.util.*;

public class Hotel {
    private List<Room> hotelRooms;
    private List<Booking> hotelBookings;

    public Hotel() {
        hotelRooms = SaveToJson.readRooms();
        hotelBookings = SaveToJson.readBookings();
    }

    public void createRoom(Room room){
        for (Room r : hotelRooms) {
            if (r.getNumber() == room.getNumber()) {
                System.out.println("Room with this number already exists!");
                return;
            }
        }
        hotelRooms.add(room);
        SaveToJson.saveToJsonRooms(hotelRooms);
        System.out.println("Room added successfully");
    }
    public void deleteRoom(int number){
        boolean roomExist=false;
        for (Room r:hotelRooms){
            if (r.getNumber()==number){
                roomExist = true;
                break;
            }
        }

        if (!roomExist){
            System.out.println("There's no room with such number");
            return;
        }
        hotelRooms.removeIf(room->room.getNumber()==number);
        SaveToJson.saveToJsonRooms(hotelRooms);
        System.out.println("Room deleted");
    }

    public void readRoom(){
        for (Room r : hotelRooms){
            System.out.println("Room number: "+r.getNumber()+"\n"+
                    "Size: "+ r.getRoomSize()+"\n"+
                    "Price: "+r.getPrice()+"\n"+
                    "Booking: "+ (r.getAvailable()?"Available\n":"Not Available\n"));
        }
    }

    public void updateBook(int number, Customer customer){
        for (Room r : hotelRooms){
            if (r.getNumber() == number && r.getAvailable()){
                r.setAvailable(true);
                hotelBookings.add(new Booking(r, customer));
                System.out.println("Room has booked");
                return;
            } else if (!r.getAvailable()) {
                System.out.println("Room isn't available ");
            }else{
                System.out.println("There is no such room");
            }
        }
        SaveToJson.saveToJsonBookings(hotelBookings);
    }

    public  void readBookings(){
        for (Booking b : hotelBookings){
            System.out.println("Room number: "+b.getRoom().getNumber()+"\n"+
                    "Size: "+ b.getRoom().getRoomSize()+"\n"+
                    "Price: "+b.getRoom().getPrice()+"\n"+
                    "Customer: "+b.getCustomer().getName()+"\n");
        }
    }

    public void cancelBook(int number){
        for(Booking b : hotelBookings){
            if (b.getRoom().getNumber()==number){
                b.getRoom().setAvailable(true);
                hotelBookings.remove(b);
                System.out.println("Booking deleted");
                SaveToJson.saveToJsonBookings(hotelBookings);
                return;
            }
            System.out.println("Wrong booking number");
        }
    }
}
