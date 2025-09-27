import java.util.Scanner;

public class Main 
{
    public static void main(String[] args) 
    {
        Office office = Office.getInstance();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to Smart Office Facility Management");

        while (true) 
        {
            System.out.println("\nOptions:");
            System.out.println("1. Configure Rooms");
            System.out.println("2. Set Room Capacity");
            System.out.println("3. Book Room");
            System.out.println("4. Cancel Booking");
            System.out.println("5. Add Occupants");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            try 
            {
                int option = Integer.parseInt(scanner.nextLine());

                switch (option) 
                {
                    case 1:
                        System.out.print("Enter number of meeting rooms: ");
                        int numRooms = Integer.parseInt(scanner.nextLine());
                        System.out.print("Enter default maximum capacity for each room: ");
                        int defaultCapacity = Integer.parseInt(scanner.nextLine());
                        office.configureRooms(numRooms, defaultCapacity);
                        break;
                    case 2:
                        System.out.print("Enter room number: ");
                        int roomNum = Integer.parseInt(scanner.nextLine());
                        System.out.print("Enter new capacity: ");
                        int capacity = Integer.parseInt(scanner.nextLine());
                        office.setRoomCapacity(roomNum, capacity);
                        break;
                    case 3:
                        System.out.print("Enter room number: ");
                        int bookRoomNum = Integer.parseInt(scanner.nextLine());
                        System.out.print("Enter start time (e.g., 09:00): ");
                        String startTime = scanner.nextLine();
                        System.out.print("Enter duration (minutes): ");
                        int duration = Integer.parseInt(scanner.nextLine());
                        Room bookRoom = office.getRoom(bookRoomNum);
                        if (bookRoom != null) {
                            bookRoom.bookRoom(startTime, duration);
                        } else {
                            System.out.println("Room does not exist.");
                        }
                        break;
                    case 4:
                        System.out.print("Enter room number: ");
                        int cancelRoomNum = Integer.parseInt(scanner.nextLine());
                        Room cancelRoom = office.getRoom(cancelRoomNum);
                        if (cancelRoom != null) {
                            cancelRoom.cancelBooking();
                        } else {
                            System.out.println("Room does not exist.");
                        }
                        break;
                    case 5:
                        System.out.print("Enter room number: ");
                        int addRoomNum = Integer.parseInt(scanner.nextLine());
                        System.out.print("Enter number of occupants: ");
                        int occupants = Integer.parseInt(scanner.nextLine());
                        Room addRoom = office.getRoom(addRoomNum);
                        if (addRoom != null) {
                            addRoom.setOccupancy(occupants);
                        } else 
                        {
                            System.out.println("Room does not exist.");
                        }
                        break;
                    case 6:
                        System.out.println("Exiting...");
                        scanner.close();
                        return;
                    default:
                        System.out.println("Invalid option. Please enter a number between 1 and 6.");
                }
            } catch (NumberFormatException e) 
            {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }
}