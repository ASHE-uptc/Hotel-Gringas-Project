package Classes;

import java.io.*;
import java.util.*;

public class RoomsLoader {
    public static List<Room> LoadRooms(String pathFile){
        List<Room> rooms=new ArrayList<>();

        try (BufferedReader buffer_reader=new BufferedReader(new FileReader("roomlist.txt"))){
            String line;
            while ((line=buffer_reader.readLine())!=null) {

                String [] values=line.split(",");
                
                short number=Short.parseShort(values[0]);
                String type=values[1];
                int price=Integer.parseInt(values[2]);
                Boolean disponibility=Boolean.parseBoolean(values[3]);

                rooms.add(new Room(number, type, price, disponibility));
            }
        }
         catch (Exception e) {
            e.printStackTrace();
        }
        return rooms;
    }
}
