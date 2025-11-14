CREATE DATABASE flightdb1;
USE flightdb;

CREATE TABLE flight_booking (
    booking_id INT PRIMARY KEY,
    passenger_name VARCHAR(100),
    flight_name VARCHAR(100),
    source VARCHAR(50),
    destination VARCHAR(50),
    seat_class VARCHAR(50),
    status VARCHAR(50)
);
