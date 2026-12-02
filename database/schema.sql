CREATE DATABASE IF NOT EXISTS petcare_db;
USE petcare_db;
CREATE TABLE IF NOT EXISTS users(
 user_id INT AUTO_INCREMENT PRIMARY KEY, full_name VARCHAR(100) NOT NULL,
 email VARCHAR(120) NOT NULL UNIQUE, phone VARCHAR(20),
 username VARCHAR(50) NOT NULL UNIQUE, password VARCHAR(100) NOT NULL,
 role VARCHAR(20) NOT NULL);
CREATE TABLE IF NOT EXISTS shelters(
 shelter_id INT AUTO_INCREMENT PRIMARY KEY, shelter_name VARCHAR(100) NOT NULL,
 address VARCHAR(255) NOT NULL, phone VARCHAR(20), capacity INT NOT NULL);
CREATE TABLE IF NOT EXISTS pets(
 pet_id INT AUTO_INCREMENT PRIMARY KEY, pet_name VARCHAR(80) NOT NULL,
 species VARCHAR(40) NOT NULL, breed VARCHAR(60), age_years INT NOT NULL,
 gender VARCHAR(20), health_status VARCHAR(100),
 availability VARCHAR(30) NOT NULL DEFAULT 'AVAILABLE',
 shelter_id INT, FOREIGN KEY(shelter_id) REFERENCES shelters(shelter_id));
CREATE TABLE IF NOT EXISTS adoption_requests(
 request_id INT AUTO_INCREMENT PRIMARY KEY, pet_id INT NOT NULL, adopter_id INT NOT NULL,
 request_date DATE NOT NULL, status VARCHAR(20) NOT NULL DEFAULT 'PENDING',
 FOREIGN KEY(pet_id) REFERENCES pets(pet_id), FOREIGN KEY(adopter_id) REFERENCES users(user_id));
CREATE TABLE IF NOT EXISTS rescue_cases(
 rescue_id INT AUTO_INCREMENT PRIMARY KEY, animal_description VARCHAR(255) NOT NULL,
 rescue_location VARCHAR(255) NOT NULL, reported_by VARCHAR(100) NOT NULL,
 rescue_date DATE NOT NULL, case_status VARCHAR(30) NOT NULL);
CREATE TABLE IF NOT EXISTS medical_records(
 record_id INT AUTO_INCREMENT PRIMARY KEY, pet_id INT NOT NULL, visit_date DATE NOT NULL,
 treatment VARCHAR(255) NOT NULL, veterinarian VARCHAR(100), notes VARCHAR(255),
 FOREIGN KEY(pet_id) REFERENCES pets(pet_id));
CREATE TABLE IF NOT EXISTS donations(
 donation_id INT AUTO_INCREMENT PRIMARY KEY, donor_name VARCHAR(100) NOT NULL,
 amount DECIMAL(10,2) NOT NULL, donation_date DATE NOT NULL, purpose VARCHAR(150));
INSERT IGNORE INTO users(full_name,email,phone,username,password,role)
VALUES('System Administrator','admin@petcare.local','0000000000','admin','admin123','ADMIN');
INSERT INTO shelters(shelter_name,address,phone,capacity)
SELECT 'Happy Paws Shelter','Main Road, City','9999999999',30
WHERE NOT EXISTS(SELECT 1 FROM shelters WHERE shelter_name='Happy Paws Shelter');
INSERT INTO pets(pet_name,species,breed,age_years,gender,health_status,availability,shelter_id)
SELECT 'Buddy','Dog','Indie',2,'Male','Healthy','AVAILABLE',shelter_id FROM shelters
WHERE shelter_name='Happy Paws Shelter'
AND NOT EXISTS(SELECT 1 FROM pets WHERE pet_name='Buddy' AND species='Dog');
