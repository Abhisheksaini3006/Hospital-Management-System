# Hospital Management System

Java console project for learning JDBC and MySQL with synthetic patient and doctor records.

## Setup

Install a JDK and MySQL Connector/J. Create a local database named `hospital_db` and run the following SQL in it.

```sql
CREATE TABLE patients (
  patient_id INT PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(100), age INT, gender VARCHAR(50), contact VARCHAR(30),
  medical_history VARCHAR(255), admission_date DATE, discharge_date DATE
);
CREATE TABLE doctors (
  doctor_id INT PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(100), specialization VARCHAR(100), experience INT, shift_timing VARCHAR(50)
);
```

Set the database connection in your local environment. Use a dedicated least-privilege database account.

```bash
export HOSPITAL_DB_URL='jdbc:mysql://localhost:3306/hospital_db'
export HOSPITAL_DB_USER='your_local_user'
export HOSPITAL_DB_PASSWORD='your_local_password'
mkdir -p build
javac -d build src/*.java
java -cp "build:$MYSQL_CONNECTOR_JAR" src.HospitalManagement
```

Set `MYSQL_CONNECTOR_JAR` to your local Connector/J JAR path. Windows uses a semicolon in the classpath.

## Limitations

This is an educational console application. Use synthetic records only. It lacks user authentication, authorization and audit logging. Never commit credentials or real patient data.
