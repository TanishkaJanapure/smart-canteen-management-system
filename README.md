# Smart Canteen – Demand & Inventory Management System

A Java and MySQL-based console application designed to manage canteen food orders, billing, ingredient inventory, supplier purchases, and food waste records.

## Project Overview

The Smart Canteen Demand & Inventory Management System helps simplify daily canteen operations through a structured database and a Java-based application.

It supports student registration and login, food ordering, order tracking, inventory management, purchase recording, waste tracking, and administrative reports.

## Technologies Used

- **Programming Language:** Java 21
- **Database:** MySQL 8.0
- **Database Connectivity:** JDBC
- **Build Tool:** Maven
- **IDE:** Visual Studio Code
- **Database Tool:** MySQL Workbench
- **Version Control:** Git and GitHub

## Features

### Student Module
- Student registration and login
- Secure password hashing using PBKDF2
- View available food items
- Place food orders
- Automatic bill calculation
- View personal order history

### Admin Module
- Admin login and access control
- Manage food items
- Manage ingredients and stock
- Manage suppliers
- Record ingredient purchases
- Record food waste
- View all customer orders
- Update order status
- Generate management reports

### Inventory Management
- Track ingredient stock quantities
- Automatically deduct ingredients when orders are placed
- Record new purchases
- Track ingredient wastage
- Monitor low-stock ingredients

### Reports
- Total sales report
- Daily sales report
- Top-selling food items
- Low-stock ingredient report
- Purchase report
- Waste report

## Database Design

The project uses a relational MySQL database named `smart_canteen`.

It contains nine tables:

1. `users`
2. `food_items`
3. `ingredients`
4. `orders`
5. `order_items`
6. `food_ingredients`
7. `suppliers`
8. `purchases`
9. `waste_records`

The database uses primary keys, foreign keys, and relational constraints to maintain data consistency.

## Project Structure

```text
smart-canteen/
│
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/canteen/
│   │           ├── dao/
│   │           ├── model/
│   │           ├── service/
│   │           ├── util/
│   │           └── Main.java
│   │
│   └── test/
│
├── pom.xml
├── smart_canteen_schema.sql
├── smart_canteen_sample_data.sql
├── ER_Diagram.png
└── README.md
```

## Setup and Installation

### Prerequisites

Install the following:

- Java JDK 21
- MySQL Server 8.0 or later
- Apache Maven
- Visual Studio Code or another Java IDE

### Step 1: Clone the Repository

```bash
git clone ttps://github.com/TanishkaJanapure/smart-canteen-management-system.git
cd smart-canteen
```

### Step 2: Create the Database

Open MySQL Workbench and execute:

```sql
CREATE DATABASE smart_canteen;
```

Import the database structure by executing `smart_canteen_schema.sql`.

To insert the sample records, execute `smart_canteen_sample_data.sql`.

### Step 3: Configure Database Connection

Set the following environment variables before running the application:

```text
DB_URL=jdbc:mysql://localhost:3306/smart_canteen
DB_USER=your_mysql_username
DB_PASSWORD=your_mysql_password
```

Replace the username and password with your own MySQL credentials.

Do not commit database passwords or other private credentials to GitHub.

### Step 4: Build the Project

```bash
mvn clean compile
```

### Step 5: Run the Application

```bash
mvn exec:java
```

The console menu will appear. Follow the menu instructions to register as a student or log in as an administrator.

## Key Concepts Implemented

- Object-Oriented Programming (OOP)
- Java Collections
- JDBC and PreparedStatement
- CRUD operations
- Relational database design
- Primary and foreign keys
- SQL joins and aggregate functions
- Database transactions
- Password hashing
- Exception handling
- Maven project management

## Testing

The application was tested for:

- Database connectivity
- Student registration and login
- Invalid password handling
- Admin access control
- Food ordering and bill calculation
- Ingredient stock deduction
- Purchase and waste recording
- Student order history
- Admin order management
- Order status updates
- Management reports

## Future Scope

- Graphical user interface
- Online payment integration
- Demand forecasting using historical sales data
- Automated low-stock alerts

## Author

**Tanishka Nitin Janapure**

B.E. Information Technology

International Institute of Information Technology, Pune

---

*Developed as a Java and SQL-based academic project.*
