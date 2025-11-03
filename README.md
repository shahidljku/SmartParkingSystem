# Smart Parking Management System

A console-based Java application for managing parking lot operations with automated fee calculation based on vehicle type and parking duration.

## 🚗 Project Overview

This system allows parking lot administrators to:
- Register vehicles entering the parking lot with timestamp
- Remove vehicles and automatically calculate parking fees
- View all currently parked vehicles
- Support different vehicle types (car, bike, truck) with varying rates

## 🎯 Features

- **Dynamic Vehicle Management**: Add and remove vehicles with real-time tracking
- **Automated Fee Calculation**: Calculate fees based on:
  - Vehicle type (Car: ₹100/hour, Bike: ₹50/hour, Truck: ₹200/hour)
  - Parking duration (calculated in hours)
- **Case-Insensitive Input**: Vehicle types are normalized to lowercase
- **Time Tracking**: Uses Java's LocalDateTime API for precise entry/exit tracking
- **User-Friendly Interface**: Console-based menu system

## 🛠️ Technologies Used

- **Language**: Java
- **Data Structures**: ArrayList for dynamic vehicle storage
- **Time API**: java.time.LocalDateTime and Duration
- **Collections Framework**: List interface with ArrayList implementation

## 📋 System Requirements

- Java Development Kit (JDK) 8 or higher
- Command line or terminal access

## 🚀 How to Run

1. **Clone the repository**:
