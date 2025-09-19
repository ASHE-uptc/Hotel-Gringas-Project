import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import Classes.Client;
import Classes.RoomsLoader;
import Classes.Reservation;
import Classes.Room;


public class Hotel{
    
    public static void main(String[] args) throws Exception {
        boolean exit=false;
        Scanner ent=new Scanner(System.in);

        List<Room> hotelroomList=RoomsLoader.LoadRooms("roomslist.txt");
        List<Reservation> reservations = new ArrayList<>();
        while (exit!=true) {
            
            
            System.out.println("Welcome to the Gringas Hotel---------------------------- \n"+ 
            "Choose an option:\n"+
            "1) See available Rooms.\n"+
            "2) Select a Room to Reserve.\n"+
            "3) Show reservations made.\n"+
            "----------------------------------------------------------------------");
            short optn=ent.nextShort();
           
    
        
            switch (optn) {
                    case 1:
                        System.out.println("Room Catalog B=B=B=B=B=B=B=B=B=B=B=B=B=B=B=B=B=B=B=B=B");
                        System.out.println("This is our room catalog:");    
                        for (Room r : hotelroomList) {
                            System.out.println(r);
                        }

                        System.out.println("-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+\n"+
                        "Enter 0 to back");

                        short op=ent.nextShort();

                        if (op==0) {
                            break;
                        }

                        break;

                    case 2:
                    boolean repeat=true;
                        do {
                        //Ask Room number
                        System.out.println("To reserve a room, please enter the number of that room or enter 0 to back.");
                        short num_selected=ent.nextShort();

                        if (num_selected==0) { //0 to back to menu
                            repeat=false;
                            break;
                        }

                        Room selected_Room=null;
                        
                        for (Room r : hotelroomList) {
                            if (r.getRoom_number()==num_selected) {
                                selected_Room=r;
                                break;
                            }
                        }

                        if (!selected_Room.isRoom_availability()) {
                            System.out.println("Room "+num_selected+" is reserved. Try again."); //Try again the number
                            continue;
                        }

                        selected_Room.setRoom_availability(false); //The room puts in reserve
                        System.out.println("\nYou reserved the Room number: " + selected_Room.getRoom_number());
                    
                        ent.nextLine(); // clean buffer
                        System.out.println("\nEnter your user data to continue:");
                        System.out.print("Name: ");
                        String client_name = ent.nextLine();

                        System.out.print("ID: ");
                        String client_id = ent.nextLine();
                        System.out.print("Days of Stay: ");
                        short client_staydays = ent.nextShort();
                        System.out.print("\n");
                        Client client = new Client(client_name, client_id);
                        LocalDateTime res_entrydate = LocalDateTime.now();
                        LocalDateTime res_exitdate=LocalDateTime.now().plusDays(client_staydays);

                    Reservation reservation = new Reservation(client, selected_Room, client_staydays, res_entrydate, res_exitdate);
                        
                    reservations.add(reservation);

                        System.out.println("Reservation completed for Client: " + client.getClient_name()+".\n");
                        } while (repeat=true);
                        break;
                    case 3:
                        if (hotelroomList.isEmpty()) {
                            System.out.println("You didn't make any reservation yet.");
                        }
                        else{
                            int counter=1;
                            System.out.println("Actual Reservations ||||||||||||||||||||||||||||||||||||||||||||||||||||");
                            
                                    for (Reservation r : reservations) {
                                    System.out.println("Reservation No. "+(counter++)+"__________________________________"+"\n"+r);
                                    }
                            
                            System.out.println("-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+\n"+
                        "Enter 0 to back");

                        short op3=ent.nextShort();

                        if (op3==0) {
                            break;
                        }
                    }
            }
        }  
    }
}


