interface Inter 
{
    void update(Room room);
}

class LightControl implements Inter
{
    public void update(Room room) 
    {
        if (room.isOccupied()) 
        {
            System.out.println("Lights in Room " + room.getRoomNumber() + " turned on.");
        } else 
        {
            System.out.println("Lights in Room " + room.getRoomNumber() + " turned off.");
        }
    }
}

class ACControl implements Inter
{
    public void update(Room room) 
    {
        if (room.isOccupied()) 
        {
            System.out.println("AC in Room " + room.getRoomNumber() + " turned on.");
        } else 
        {
            System.out.println("AC in Room " + room.getRoomNumber() + " turned off.");
        }
    }
}