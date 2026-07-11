# Ticket Booking System

A robust, layered Java application that simulates a ticket booking platform. This project provides a complete flow for users to authenticate, browse events, and book tickets, featuring a Command-Line Interface (CLI) and comprehensive database interactions. It is designed with clean architecture principles and includes mechanisms to handle and test concurrent bookings.

## 🏗️ Architecture & Project Structure

The application is structured into distinct layers to separate concerns, ensuring maintainability and scalability:

### 1. Models (`com.ticketbooking.Models`)
The data representation layer that defines the core entities of the system:
* **`User`**: Represents system users (customers and admins).
* **`Event`**: Represents the events available for booking.
* **`Seat`**: Represents individual seats, tracking their availability status.
* **`Booking`**: Stores details about a user's ticket booking.
* **`BookingLog`**: Maintains historical logs of booking activities.

### 2. Repository (`com.ticketbooking.Repository`)
The Data Access Layer that interacts directly with the MySQL database using JDBC.
* **`UserRepository`**, **`EventRepository`**, **`SeatRepository`**, **`BookingRepository`**, **`BookingLogRepository`**
* Responsible for executing SQL queries for CRUD operations.

### 3. Service (`com.ticketbooking.Service`)
The Business Logic Layer that bridges the Controllers and Repositories.
* **`UserService`**: Handles user registration, authentication, and validation.
* **`EventService`**: Manages event-related operations.
* **`BookingService`**: Contains the core logic for the booking process, ensuring that seat availability is checked and updated atomically to prevent double-booking.

### 4. Controller (`com.ticketbooking.Controller`)
The Request Handling Layer that manages application flow.
* **`AuthController`**: Manages the login and authentication flow.
* **`AdminController`**: Handles administrative capabilities.
* **`SimulationController`**: Used for simulating concurrent user traffic and testing system load.

### 5. CLI (`com.ticketbooking.TicketBookingCLI`)
* **`TicketBookingCLI`**: The interactive Command-Line Interface providing users with a menu-driven experience to interact with the application.

### 6. Utility (`com.ticketbooking.Util`)
* **`DBConnection`**: Manages the JDBC connection to the MySQL database.

## ⚙️ Technologies Used

* **Language**: Java 21
* **Database**: MySQL (via `mysql-connector-j` 8.0.33)
* **Build Tool**: Maven

## 🧪 Testing

The project includes a suite of tests located in `com.ticketbooking.Test` to ensure system reliability:
* **`DBtest`**: Verifies successful database connectivity.
* **`TestRepository` & `BookingRepoTest`**: Tests the database query operations.
* **`BookingServTest`**: Validates the business rules in the booking service.
* **`MultiThreadBookingTest`**: Critical tests that verify the system's ability to handle concurrent booking requests safely without double-booking the same seat.

## 🚀 Getting Started

1. **Database Setup**: Ensure MySQL is running and the database schema is created. You will need to configure your database credentials (likely in `DBConnection.java`).
2. **Build the Project**: Use Maven to install dependencies and compile the project.
   ```bash
   mvn clean install
   ```
3. **Run the Application**: Execute `Main.java` to launch the `TicketBookingCLI` and interact with the system.

## 📝 Notes
Design notes and layout plans are available in the `Content` directory for reference on administrative authentication and repository design.
