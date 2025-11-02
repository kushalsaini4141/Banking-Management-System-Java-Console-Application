Banking Management System — Java Console Application

A console-based Banking Management System built in Core Java demonstrating real-world banking operations using OOP, Collections, and Layered Architecture.

✨ Features
👨‍💼 Admin Module

Add new customers

View user transactions

Check user account balance

Approve cheque book requests

Logout

👤 Customer Module

Login with username & password

Check account balance

Transfer funds to another user

View all transactions

Request cheque book

Logout

🧠 Key Concepts Used

Core Java

Object-Oriented Programming (OOP)

Collections Framework (List, Set, Map)

Stream API

Layered Architecture (Entity → Repository → Service → UI)

📂 Project Structure
src/
└── com.bank
├── entity
│   ├── Users.java
│   └── Transaction.java
├── repository
│   └── UserRepository.java
├── service
│   └── UserService.java
└── main
└── Main.java

👥 Default Login Credentials
Role	Username	Password
Admin	kushal	saini
Customer	abhi	sharma
Customer	alllll	yadav

New customers can be added via Admin panel.

▶️ How to Run
Using IDE (IntelliJ/Eclipse/VS Code)

Open the project

Run Main.java

Using Terminal
javac Main.java
java Main

🧾 Sample Console UI
Enter Username:
kushal
Enter Password:
saini

Welcome Admin!

1. Logout
2. Create Customer
3. View User Transactions
4. Check User Balance
5. Approve Cheque Book Request

🚀 Future Enhancements

Integrate database (MySQL / JDBC)

File-based data storage

Password encryption

GUI or Web interface (Java Swing / Spring Boot)

ATM and Loan module

PDF statement export

👨‍💻 Author

Kushal Saini

📧 Email: kushalsaini4141@gmail.com

🔗 LinkedIn: www.linkedin.com/in/kushal-saini-a0aaa124a