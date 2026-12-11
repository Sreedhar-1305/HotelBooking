# Hotel Booking Management System

A console-based Java application for managing hotel bookings. It uses JDBC to perform CRUD operations in MySQL and Maven to manage dependencies.

## Features

| Menu option | Operation |
|---|---|
| `1` | Add a booking |
| `2` | View all bookings |
| `3` | Find a booking by ID |
| `4` | Update a booking |
| `5` | Delete a booking |
| `6` | Exit |

Each booking stores a booking ID, customer name, room number, room type, number of days, and total amount. The application uses JDBC prepared statements to pass values to SQL queries.

## Technologies

- Java
- JDBC and MySQL Connector/J
- MySQL
- Maven
- Eclipse IDE

## Database setup

Start MySQL and run this script in MySQL Workbench or another MySQL client.

```sql
CREATE DATABASE IF NOT EXISTS kodnest;
USE kodnest;

CREATE TABLE IF NOT EXISTS bookings (
    booking_id INT PRIMARY KEY,
    customer_name VARCHAR(100) NOT NULL,
    room_number INT NOT NULL,
    room_type VARCHAR(50) NOT NULL,
    no_of_days INT NOT NULL,
    total_amount DECIMAL(10, 2) NOT NULL
);
```

To test the read operations, optionally add a sample booking. Run this insert once, or use a different booking ID if `1001` already exists.

```sql
INSERT INTO bookings
    (booking_id, customer_name, room_number, room_type, no_of_days, total_amount)
VALUES
    (1001, 'Priya Sharma', 101, 'Standard', 2, 3000.00);
```

## Configure the connection

Use `jdbc:mysql://localhost:3306/kodnest` as the JDBC URL. To keep credentials out of source control, use environment variables in `App.java`.

```java
con = DriverManager.getConnection(
    "jdbc:mysql://localhost:3306/kodnest",
    System.getenv("DB_USER"),
    System.getenv("DB_PASSWORD")
);
```

In Eclipse, open **Run → Run Configurations… → Java Application → Environment** and set `DB_USER` and `DB_PASSWORD` for your local MySQL account.

## Run in Eclipse

1. Select **File → Import… → Maven → Existing Maven Projects**.
2. Select the project folder that contains `pom.xml` and click **Finish**.
3. Open `src/main/java/Kodnest/hotelbooking/App.java`.
4. Run `App.java` as a **Java Application** using the run configuration with your database credentials.
5. Enter `2` to list bookings, or enter `3` and search for booking ID `1001` if you inserted the sample row.
