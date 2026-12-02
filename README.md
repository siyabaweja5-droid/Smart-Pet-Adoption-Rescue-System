# Smart Pet Adoption & Rescue Management System

Beginner-friendly Java console project using MySQL and JDBC.

## Requirements
- JDK 8+
- MySQL Server
- MySQL Connector/J (only the JDBC driver; confirm with your instructor that it is allowed)

## Setup
1. Run `database/schema.sql` in MySQL Workbench.
2. Open `src/config/DBConnection.java` and set your MySQL username/password.
3. Put the MySQL Connector/J JAR in `lib/` and name it `mysql-connector-j.jar`.
4. Compile and run:

macOS/Linux:
```bash
mkdir -p out
javac -cp "lib/mysql-connector-j.jar" -d out $(find src -name "*.java")
java -cp "out:lib/mysql-connector-j.jar" app.Main
```

Windows PowerShell:
```powershell
mkdir out
javac -cp "lib/mysql-connector-j.jar" -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
java -cp "out;lib/mysql-connector-j.jar" app.Main
```

Starter admin login: `admin` / `admin123`

## Modules
Adopter registration/login, pet listing/search, pet management, adoption requests and approval, rescue reports, shelters, medical records, donations, and a summary report.

## Learning and evaluation note
This is a learning prototype. Read, run, test, and modify it yourself; do not submit it blindly. Your evaluation notice requires genuine student contribution and regular GitHub progress. Passwords are plain text in this beginner prototype and are not suitable for real-world use.
