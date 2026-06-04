# Smart Home Management System

## Project Overview
This project is a **Java-based Smart Home Management System** that simulates the management and control of electronic devices inside a house.

The system supports two types of users:
- **Admin**: manages rooms, devices, system settings, power modes, and time modes
- **User**: controls devices (turn on/off, standby) and monitors system status

The system enforces constraints such as:
- Maximum allowed power consumption
- Day / Night mode restrictions
- Handling of noisy and critical devices
- Standby queues for deferred activation

---

## Key Features

### Admin Functionalities
- Add / delete / search rooms
- Add / delete / search devices
- Change admin and user passwords
- Switch power modes:
  - LOW (1000W)
  - NORMAL (4000W)
  - HIGH (10000W)
- Set day / night mode

---

### User Functionalities
- View all rooms and devices
- Search rooms or devices
- Turn devices ON / OFF / STANDBY
- Monitor running devices
- Check standby lists (power & day waiting lists)
- View current power consumption
- Turn off entire rooms or all devices

---

## System Architecture

### Device (Base Class)
Represents a generic smart device with:
- ID, name, status (On/Off/Standby)
- Max power consumption
- Critical flag (requires admin confirmation)

---

### Light (Subclass of Device)
- Adjustable intensity (0–100%)
- Power consumption depends on intensity level
- Overloaded turnOn methods

---

### Appliance (Subclass of Device)
- Multiple power levels (array of percentages)
- Noisy flag (restricted at night)
- Level-based power consumption

---

### Room
- Contains a list of devices
- Tracks:
  - Number of lights/appliances
  - Current power consumption
- Supports device search and management

---

### ManagementSystem
Core controller of the application:
- Manages rooms and devices
- Enforces:
  - Power constraints
  - Day/night rules
  - Standby queues
- Handles:
  - Admin mode
  - User control mode
- Ensures system consistency at all times

---

## System Logic Highlights

- Devices cannot exceed system power limits
- Noisy devices are restricted at night
- Critical devices require double confirmation (admin password)
- Standby queues:
  - Power waiting list
  - Day waiting list
- Automatic reactivation when conditions allow it
- Chronological order is respected for queued devices

---

## Auhors
Joudy Bernard , Dalia El Samad and Mathew Tannous

---
## How to Run

1. Clone the repository:
```bash
git clone https://github.com/your-username/smart-home-system.git
