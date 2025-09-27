import java.util.HashMap;
import java.util.Map;

class Office 
{
    private static Office instance;
    private Map<Integer, Room> rooms = new HashMap<>();

    private Office() {}

    public static synchronized Office getInstance() 
    {
        if (instance == null) {
            instance = new Office();
        }
        return instance;
    }

    public void configureRooms(int numberOfRooms, int defaultCapacity) 
    {
        if (numberOfRooms <= 0 || defaultCapacity <= 0) 
        {
            System.out.println("Invalid number of rooms or capacity. Please enter valid positive numbers.");
            return;
        }
        for (int i = 1; i <= numberOfRooms; i++) 
        {
            Room room = new Room(i, defaultCapacity);
            room.addObserver(new LightControl());
            room.addObserver(new ACControl());
            rooms.put(i, room);
        }
        System.out.print("Office configured with " + numberOfRooms + " meeting rooms: ");
        for (int i = 1; i <= numberOfRooms; i++) {
            System.out.print("Room " + i + (i < numberOfRooms ? ", " : ".\n"));
        }
    }

    public Room getRoom(int roomNumber) 
    {
        return rooms.get(roomNumber);
    }

    public void setRoomCapacity(int roomNumber, int capacity) 
    {
        Room room = rooms.get(roomNumber);
        if (room != null) {
            room.setMaxCapacity(capacity);
        } else 
        {
            System.out.println("Room " + roomNumber + " does not exist.");
        }
    }
}