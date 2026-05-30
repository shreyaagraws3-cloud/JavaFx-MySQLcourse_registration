/* ---------------------------------------------------------
   1. CREATE DATABASE
--------------------------------------------------------- */
CREATE DATABASE IF NOT EXISTS course_registration;

/* ---------------------------------------------------------
   2. SELECT DATABASE
--------------------------------------------------------- */
USE course_registration;

/* ---------------------------------------------------------
   3. CREATE STUDENTS TABLE
--------------------------------------------------------- */
CREATE TABLE IF NOT EXISTS students (
    student_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL
);

/* ---------------------------------------------------------
   4. CREATE COURSES TABLE
--------------------------------------------------------- */
CREATE TABLE IF NOT EXISTS courses (
    course_id INT AUTO_INCREMENT PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL,
    instructor VARCHAR(100)
);

/* ---------------------------------------------------------
   5. CREATE REGISTRATIONS TABLE
      (Many-to-Many: students ↔ courses)
--------------------------------------------------------- */
CREATE TABLE IF NOT EXISTS registrations (
    registration_id INT AUTO_INCREMENT PRIMARY KEY,
    student_id INT,
    course_id INT,
    registration_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (student_id) REFERENCES students(student_id),
    FOREIGN KEY (course_id) REFERENCES courses(course_id)
);

/* ---------------------------------------------------------
   6. INSERT SAMPLE STUDENTS
--------------------------------------------------------- */
INSERT INTO students (name, email) VALUES
('Alice Johnson', 'alice@example.com'),
('Bob Smith', 'bob@example.com'),
('Charlie Brown', 'charlie@example.com');

/* ---------------------------------------------------------
   7. INSERT SAMPLE COURSES
--------------------------------------------------------- */
INSERT INTO courses (course_name, instructor) VALUES
('Introduction to Programming', 'Dr. Adams'),
('Database Systems', 'Prof. Lee'),
('Web Development', 'Ms. Carter');

/* ---------------------------------------------------------
   8. SAMPLE REGISTRATION
      (Student 1 registers for Course 2)
--------------------------------------------------------- */
INSERT INTO registrations (student_id, course_id)
VALUES (1, 2);

/* ---------------------------------------------------------
   9. VIEW ALL DATA (OPTIONAL)
--------------------------------------------------------- */
SELECT * FROM students;
SELECT * FROM courses;
SELECT * FROM registrations;
