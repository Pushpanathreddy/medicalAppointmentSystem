# Medical Appointment Booking System

A **console-based Java application** using **JDBC and MySQL** that enables patients to book appointments and admins to manage doctors, patients, and bookings.

#features
- User registration & login (admin & patient)
- Secure password storage (plain for demo; can be hashed)
- Add/Edit/Delete doctors
- Assign available time slots to doctors
- View all registered patients
- View, cancel or manage all appointments
- Generate appointment reports per doctor
- Book appointments (no double-booking)
- View past and upcoming appointments
- Cancel or update appointments
- Update profile
- Conflict detection for double bookings
- Status tracking (`booked`, `cancelled`, `completed`)
- Filter/search doctors by specialization

#Technologies Used
- Java (JDK 8+)
- JDBC
- MySQL 8.x
- MySQL Connector/J (JAR)

## Project Structure
```
medicalAppointmentSystem/
├── model/
├── dao/
├── service/
├── db/
├── ui/
├── Main.java
├── README.md
└── lib/
```

# Database Setup
1. Create a MySQL database named `medical_appointment_system`.
2. Run the SQL in `db/schema.sql` to create tables.
3. Update DB credentials in `db/DBConnection.java` if needed.

# How to Run
1. Compile all Java files (ensure MySQL Connector/J is in your classpath).
2. Run `Main.java`.

# Sample Users
- Admin: Register as admin via the console.
- Patient: Register as patient via the console.

# Future Enhancements
- Password hashing
- Email notifications
- Doctor schedule calendar view
- More robust input validation 

### How to Fix

#### 1. **Ensure the JAR is Present**
You already have `lib/mysql-connector-j-8.3.0.jar` in your project. That’s good!

#### 2. **Add the JAR to Your Classpath When Compiling and Running**

**If you are compiling and running from the command line:**

```sh
<code_block_to_apply_changes_from>
# Compile (from the project root)
javac -cp "lib/mysql-connector-j-8.3.0.jar;." -d bin src/**/*.java

# Run (from the project root)
java -cp "lib/mysql-connector-j-8.3.0.jar;bin" Main
```
- On **Windows**, use `;` as the separator (as above).
- On **Linux/Mac**, use `:` instead.

**If you are using an IDE (like IntelliJ or Eclipse):**
- Right-click the JAR in your `lib` folder and select "Add as Library" or "Add to Project."
- Make sure the JAR is listed under your project’s dependencies/build path.

#### 3. **Check Your DBConnection.java**
You already have the correct driver class:
```java
Class.forName("com.mysql.cj.jdbc.Driver");
```
No change needed here.

---

### Summary

- The error is not in your code, but in your runtime setup.
- Make sure the MySQL Connector/J JAR is on your classpath when you run your app.

---

**If you want, I can provide a ready-to-use command for your specific folder structure. Just let me know how you are compiling/running your project (command line, IntelliJ, Eclipse, etc.)!** 
