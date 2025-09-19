package Classes;


public class Room {

    private short room_number;
    private String room_type;
    private int room_price;
    private boolean room_availability;

    public Room(short room_number, String room_type, int room_price, boolean room_availability) {
        this.room_number = room_number;
        this.room_type = room_type;
        this.room_price = room_price;
        this.room_availability = room_availability;
    }

    public short getRoom_number() {
        return room_number;
    }

    public void setRoom_number(short room_number) {
        this.room_number = room_number;
    }

    public String getRoom_type() {
        return room_type;
    }

    public void setRoom_type(String room_type) {
        this.room_type = room_type;
    }

    public int getRoom_price() {
        return room_price;
    }

    public void setRoom_price(int room_price) {
        this.room_price = room_price;
    }

    public boolean isRoom_availability() {
        return room_availability;
    }

    public void setRoom_availability(boolean room_availability) {
        this.room_availability = room_availability;
    }

    @Override
    public String toString() {
        return "\nRoom Number= " + room_number + " - Room Type= " + room_type + " - Room Price= " + room_price + "\nRoom Availability= " + room_availability;
    }

    
    
    

}
