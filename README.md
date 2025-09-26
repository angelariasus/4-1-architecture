# 4+1 Architectural View Model

This project implements a **Sales Management System** developed in **Java** with **Oracle Database** for data persistence. The system was designed as part of the **Information Systems Design*** course.

The system applies the **4+1 architectural view model**, separating the software into well-defined layers:  
- **Model**: entities (User, Product, Order, Payment, OrderDetail).  
- **DAO**: data access layer using JDBC and Oracle.  
- **Service**: business logic and validation rules.  
- **Application**: console-based user interface.  

---

## System Description  

From a central console menu, the user can perform the following operations:  

- **User Management**: register, list, update, and delete clients.  
- **Product Management**: register, list, update stock, and delete items.  
- **Order Management**: create orders with multiple products, calculate totals, list orders, and view order details.  
- **Payment Management**: register partial or full payments and update order status (Pending / Paid).  

---

## Architecture

The system design follows the **4+1 architectural view model**:  

- **Logical View** → UML class diagrams, entities, relationships, and business logic.  
- **Development View** → package structure (`model/`, `dao/`, `service/`, `controller/`, `util/`, `App.java`).  
- **Process View** → workflows such as order creation and payment processing.  
- **Physical View** → Oracle database schema with tables, foreign keys, triggers, and sequences.  
- **Scenarios (Use Cases)** → customer registration, order creation, and payment handling.  

---

## Setup
### Clone the repository
```bash
git clone https://github.com/angelariasus/4+1-architecture
cd 4+1-architecture
```

### Configure Oracle connection
Edit util/ConexionOracle.java:

```java
private static final String URL = "jdbc:oracle:thin:@localhost:1521:xe";
private static final String USER = "user";
private static final String PASSWORD = "pass";
```

### Build and run (console mode)
```bash
mvn clean compile exec:java -Dexec.mainClass="com.sistema.app.Main"
```

### Key Learning Outcomes
- Application of the 4+1 architectural view model in software design.
- Clear separation of concerns: entities, data access, business logic, and user interface.
- Practical implementation of order-processing workflows in Java.
- Integration of Oracle Database with Java JDBC.
- Development of a functional prototype of a sales and inventory management system.
