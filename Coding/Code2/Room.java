import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

class Room 
{
    private int roomNumber;
    private int maxCapacity;
    private int currentOccupancy;
    private boolean isBooked;
    private boolean isOccupied;
    private List<Inter> observers = new ArrayList<>();
    private Timer autoReleaseTimer;
    private String bookingStartTime;
    private int bookingDurationMinutes;

    public Room(int roomNumber, int maxCapacity) 
    {
        this.roomNumber = roomNumber;
        this.maxCapacity = maxCapacity;
        this.currentOccupancy = 0;
        this.isBooked = false;
        this.isOccupied = false;
        this.bookingStartTime = null;
        this.bookingDurationMinutes = 0;
    }

    public void addObserver(Inter observer) 
    {
        observers.add(observer);
    }

    public void removeObserver(Inter observer) 
    {
        observers.remove(observer);
    }

    private void notifyObservers() 
    {
        for (Inter observer : observers) 
        {
            observer.update(this);
        }
    }

    public void setOccupancy(int occupancy) 
    {
        if (occupancy < 0) 
        {
            System.out.println("Invalid occupancy. Please enter a valid positive number.");
            return;
        }
        this.currentOccupancy = occupancy;
        boolean wasOccupied = isOccupied;
        this.isOccupied = occupancy >= 2;

        if (isOccupied && !wasOccupied) 
        {
            notifyObservers();
            if (autoReleaseTimer != null) 
            {
                autoReleaseTimer.cancel();
            }
        } 
        else if (!isOccupied && wasOccupied) 
        {
            startAutoReleaseTimer();
        }
        if (occupancy < 2 && !isOccupied) 
        {
            System.out.println("Room " + roomNumber + " occupancy insufficient to mark as occupied.");
        }
    }

    public void bookRoom(String startTime, int durationMinutes) 
    {
        if (isBooked) 
        {
            System.out.println("Room " + roomNumber + " is already booked during this time. Cannot book.");
            return;
        }
        isBooked = true;
        bookingStartTime = startTime;
        bookingDurationMinutes = durationMinutes;
        System.out.println("Room " + roomNumber + " booked from " + startTime + " for " + durationMinutes + " minutes.");
    }

    public void cancelBooking() 
    {
        if (!isBooked) 
        {
            System.out.println("Room " + roomNumber + " is not booked. Cannot cancel booking.");
            return;
        }
        isBooked = false;
        bookingStartTime = null;
        bookingDurationMinutes = 0;
        System.out.println("Booking for Room " + roomNumber + " cancelled successfully.");
    }

    private void startAutoReleaseTimer() 
    {
        autoReleaseTimer = new Timer();
        autoReleaseTimer.schedule(new TimerTask() 
        {
            @Override
            public void run() 
            {
                if (!isOccupied && isBooked) 
                {
                    cancelBooking();
                    setOccupancy(0);
                    System.out.println("Room " + roomNumber + " is now unoccupied. Booking released. AC and lights off.");
                }
            }
        }, 300000); 
    }

    public void setMaxCapacity(int capacity) 
    {
        if (capacity <= 0) 
        {
            System.out.println("Invalid capacity. Please enter a valid positive number.");
            return;
        }
        this.maxCapacity = capacity;
        System.out.println("Room " + roomNumber + " maximum capacity set to " + capacity + ".");
    }

    public int getRoomNumber() { return roomNumber; }
    public int getCurrentOccupancy() { return currentOccupancy; }
    public boolean isOccupied() { return isOccupied; }
    public boolean isBooked() { return isBooked; }
}