import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        property = "type"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = VipRoom.class, name = "VIP"),
        @JsonSubTypes.Type(value = commonRoom.class, name = "COMMON")
})
public abstract class Room {

    int number;
    boolean isAvailable;
    RoomSize roomSize;

    public Room(int number, RoomSize roomSize) {
        this.isAvailable = true;
        this.number = number;
        this.roomSize = roomSize;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }
    public boolean getAvailable() {
        return isAvailable;
    }

    public int getNumber() {
        return number;
    }
    public RoomSize getRoomSize() {
        return roomSize;
    }
    public abstract double getPrice();
}