Author: Ashimov Mansur \
Theme: Hotel Booking Manager
Commands for Admin:\
    1. Add Room\
    2. Delete Room\
    3. Show rooms\  
    4. Add booking\
    5. Cancel booking\
    6. Exit\
Commands for clients:\
    1. Show rooms\  
    2. Add booking\
    3. Cancel booking\
    4. Exit\

###    Data Structures Used

        1. ArrayList

* Used to store rooms and bookings:

```java
List<Room> rooms = new ArrayList<>();
List<Booking> bookings = new ArrayList<>();
```

        2.Enum

```java
RoomSize { SMALL, MEDIUM, LARGE; }
Role { ADMIN, USER; }
```

        3.Classes (OOP Structure)

* Room (abstract parent class)
* VipRoom / CommonRoom (child classes)
* Booking
* User / Customer

###    Algorithms Used

  1.Linear Search (CRUD operations)

Used to find rooms and bookings:

Time Complexity: O(n)


    2.Input Validation Algorithm

Checks correctness of user input:

File Persistence Algorithm

1. Convert Java objects → JSON (save)
2. Read JSON → Java objects (load)

   3.Modules / Functions

### 📦 FileStorage (Persistence Layer)

Handles saving and loading data:

* `saveRooms()`
* `loadRooms()`
* `saveBookings()`
* `loadBookings()`

### HotelManager (Business Logic)

Handles core operations:

* `createRoom()`
* `readRoom()`
* `deleteRoom()`
* `bookRoom()`
* `cancelBook()`

### Authorise 

* `login()`
* Stores predefined users
* Controls access (Admin/User roles)

### Validation 

* `CheckName()`
* `CheckEmail()`
* `CheckPhone()`

## 4. Challenges Faced

### 1. JSON Polymorphism Issue

* Problem: Jackson could not detect `VipRoom` and `CommonRoom`
* Solution: Used `@JsonTypeInfo` and `@JsonSubTypes`

### 2. Scanner Input Bug

* Problem: `nextInt()` + `nextLine()` caused empty input
* Solution: using `nextLine()`

### 3. Duplicate Room numbers

* Problem: Same room could be added multiple times
* Solution: Added validation before insertion


### 4. Data Persistence

* Problem: Data was lost after program restart
* Solution: Implemented JSON file storage using Jackson


##  Conclusion

This project demonstrates Object-Oriented Programming principles, file handling, validation techniques


Presentation: https://canva.link/clc2ant7ffliet5 \
Screenshots and other documents: https://drive.google.com/drive/folders/1pnD3zktn6Uz64E1RPuUt0U5MU-7SpZmM?usp=drive_link