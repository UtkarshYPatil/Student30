# Student 30 - FSD-II Practical Exam

## Program 1 (E07): JSP and Servlet Student Registration Form

Folder: `Student30_P1`

Develop a basic student registration workflow using a JSP/HTML form, a servlet and a result JSP. Collect roll number, name, course, semester and city. The servlet must read the submitted values, validate required fields, store the values as request attributes and forward the request to the result JSP using RequestDispatcher.forward(). Display a confirmation page or a clear validation message.

Web app: open the folder in IntelliJ as a Maven project and deploy it to Tomcat 10/11 (e.g. SmartTomcat).

## Program 2 (H04): Hospital Patient, Doctor and Appointment System Using JDBC DAO

Folder: `Student30_P2`

Create a Java console application for hospital administration using JDBC and the DAO pattern. Define Patient, Doctor and Appointment model classes with corresponding DAO classes. Support adding/listing patients and doctors, booking an appointment between existing patient and doctor records, searching patients by ID, and listing appointments for a selected patient. Store data in MySQL with suitable primary/foreign keys, use PreparedStatement, validate references and prevent invalid bookings. Demonstrate the complete workflow through a menu-driven main() method; no GUI is required.

Console app: open the folder in IntelliJ as a Maven project and run the class that has `main()`.

Database: MySQL `fsd2` (user `root`, password `root@123`, change in `DBConnection.java`). Create the tables with `src/main/resources/schema.sql` if present, otherwise the program creates them.
