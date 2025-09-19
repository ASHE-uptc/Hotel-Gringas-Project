package Classes;

import java.time.LocalDateTime;

public class Reservation {

    private Client res_client;
    private Room res_room;
    private short res_staydays;
    private LocalDateTime res_entrydate=LocalDateTime.now();
    private LocalDateTime res_exitdate;

    public Reservation(Client res_client, Room res_room, short res_staydays, LocalDateTime res_entrydate,
            LocalDateTime res_exitdate) {
        this.res_client = res_client;
        this.res_room = res_room;
        this.res_staydays = res_staydays;
        this.res_entrydate = res_entrydate;
        this.res_exitdate = res_exitdate;
    }

    @Override
    public String toString() {
        return "Client Information: " + res_client + "\nRoom Information: " + res_room + " - Days of Stady= " + res_staydays
                + " - Entry Date= " + res_entrydate + " - Exit Date= " + res_exitdate;
    }

    
    


}