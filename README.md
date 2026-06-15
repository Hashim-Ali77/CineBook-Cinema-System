# CineBook - Cinema Ticket Booking System

Designed and implemented as a semantic software construction framework utilizing Java Swing interfaces, automated unit testing frameworks, and decoupled data models.

## 🚀 Mandatory Lab Concepts Implemented

* **Graphical User Interface:** Built using an absolute `null` layout manager wrapped securely within a `JScrollPane` for complete cross-platform display optimization.
* **Multi-View State Routing:** Implements a dynamic intermediate `Homepage` dashboard view to handle active profile routing layouts and historical session parameters seamlessly.
* **Event Handling:** Interactive button trigger mechanics, dynamic selection updates on pricing tracking labels, and real-time text validation interception loops.
* **Exception Handling:** Strict validation guards that intercept blank string fields and actively block room/time slot overlap clashing allocations.
* **Code Refactoring:** Clean separation of concerns between user structures (`User.java`), logic verification engines (`DatabaseMock.java`), and visual containers (`QuickBillUI.java`).
* **Unit Testing:** Built-in automated diagnostic testing module running 7 distinct boundary validation test scenarios directly inside the development console terminal environment.

## 🛠️ Installation & Setup Instructions

1. Clone or download this repository file set.
2. Open **Eclipse IDE** and import the project folder workspace.
3. Right-click the project root -> **Build Path** -> **Configure Build Path**.
4. Inside the **Libraries** tab, select **Classpath** -> click **Add External JARs**.
5. Link your local copy of `jcalendar-1.4.jar` to enable the dropdown date component framework.
6. Click **Apply and Close**.
7. Clean the project compilation states via **Project** -> **Clean**.
8. Open `QuickBillUI.java` -> Press **Ctrl + F11** to build and execute.