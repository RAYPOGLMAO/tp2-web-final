CREATE DATABASE IF NOT EXISTS isimm_lab2;
USE isimm_lab2;

DROP TABLE IF EXISTS students;

CREATE TABLE students (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(60) NOT NULL,
    section VARCHAR(20) NOT NULL,
    grade DOUBLE NOT NULL
);

INSERT INTO students (name, section, grade) VALUES
('Ali', 'GL', 15.5),
('Sarra', 'GL', 12.0),
('Youssef', 'RT', 14.0),
('Meriem', 'RT', 17.0);

SELECT * FROM students;
SELECT COUNT(*) AS total_students FROM students;
