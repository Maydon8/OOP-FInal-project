import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Hotel hotel = new Hotel();
        Authorization auth = new Authorization();

        System.out.println("|| LOGIN ||");

        System.out.print("Username: ");
        String username = scan.next();
        System.out.print("Password: ");
        String password = scan.next();
        User currentUser = auth.login(username, password);

        if (currentUser == null) {
            System.out.println("Invalid credentials!");
            return;
        }

        System.out.println("Welcome " + currentUser.getUsername() + " (" + currentUser.getRole() + ")");

        while (true) {
            if (currentUser.getRole() == Role.ADMIN) {
                System.out.println("""
                    1. Add room
                    2. Show the rooms
                    3. Delete room
                    4. Book room
                    5. Show bookings
                    6. Cancel Booking
                    7. Exit
                    """);
            } else {
                System.out.println("""
                    1. Show the rooms
                    2. Book room
                    3. Cancel Booking
                    4. Exit
                    """);
            }
            int func = scan.nextInt();
            if (currentUser.getRole() == Role.ADMIN){
            switch (func) {

                case 1:
                    System.out.println("Room number: ");
                    int numberForCreate = scan.nextInt();

                    System.out.println("1. VIP\n2. Common");
                    int type = scan.nextInt();

                    System.out.println("""
                            Size
                            1. Small
                            2. Medium
                            3. Large
                            """);
                    int size = scan.nextInt();

                    RoomSize size1 = switch (size) {
                        case 2 -> RoomSize.MEDIUM;
                        case 3 -> RoomSize.LARGE;
                        default -> RoomSize.SMALL;
                    };

                    Room room;
                    if (type == 1) {
                        room = new VipRoom(numberForCreate, size1);
                    } else {
                        room = new commonRoom(numberForCreate, size1);
                    }

                    hotel.createRoom(room);
                    break;

                case 2:
                    hotel.readRoom();
                    break;

                case 3:
                    System.out.println("Room number: ");
                    int numberForDelete = scan.nextInt();
                    hotel.deleteRoom(numberForDelete);
                    break;

                case 4:
                    System.out.println("Room number for booking: ");
                    int numberForBooking = scan.nextInt();
                    scan.nextLine();

                    String name;
                    do {
                        System.out.println("Name: ");
                        name = scan.nextLine();
                        if (!Checker.nameChecker(name)) {
                            System.out.println("Invalid name");
                        }
                    } while (!Checker.nameChecker(name));

                    String email;
                    do {
                        System.out.println("Email: ");
                        email = scan.nextLine();
                        if (!Checker.emailChecker(email)) {
                            System.out.println("Invalid email");
                        }
                    } while (!Checker.emailChecker(email));

                    String phone;
                    do {
                        System.out.println("Phone number: ");
                        phone = scan.nextLine();
                        if (!Checker.phoneChecker(phone)) {
                            System.out.println("Invalid phone");
                        }
                    } while (!Checker.phoneChecker(phone));

                    hotel.updateBook(numberForBooking,
                            new Customer(name, email, phone));
                    break;
                case 5:
                    hotel.readBookings();
                case 6:
                    System.out.println("Room number for canceling booking: ");
                    int numberForCancelling = scan.nextInt();
                    hotel.cancelBook(numberForCancelling);
                    break;

                case 7:
                    System.out.println("Goodbye");
                    System.exit(0);
            }
        }
            else {
                System.out.println("""
                1. Show the rooms
                2. Book room
                3. Cancel Booking
                4. Exit
                """);

                switch (func){

                    case 1:
                        hotel.readRoom();
                        break;

                    case 2:
                        System.out.println("Room number for booking: ");
                        int numberForBooking = scan.nextInt();
                        scan.nextLine();

                        String name;
                        do {
                            System.out.println("Name: ");
                            name = scan.nextLine();
                            if (!Checker.nameChecker(name)) {
                                System.out.println("Invalid name");
                            }
                        } while (!Checker.nameChecker(name));

                        String email;
                        do {
                            System.out.println("Email: ");
                            email = scan.nextLine();
                            if (!Checker.emailChecker(email)) {
                                System.out.println("Invalid email");
                            }
                        } while (!Checker.emailChecker(email));

                        String phone;
                        do {
                            System.out.println("Phone number: ");
                            phone = scan.nextLine();
                            if (!Checker.phoneChecker(phone)) {
                                System.out.println("Invalid phone.");
                            }
                        } while (!Checker.phoneChecker(phone));

                        hotel.updateBook(numberForBooking,
                                new Customer(name, email, phone));
                        break;

                    case 3:
                        System.out.println("Room number for canceling booking: ");
                        int numberForCancelling = scan.nextInt();
                        hotel.cancelBook(numberForCancelling);
                        break;

                    case 4:
                        System.out.println("Goodbye");
                        System.exit(0);
                }
            }
        }
    }
}