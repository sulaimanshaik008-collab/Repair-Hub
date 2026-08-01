# Repair Hub - Service Management System

A Java console application for managing device repair requests at a service centre. Built around two device categories — **Mobiles** and **Laptops** — each with Hardware and Software service branches, matching the structure of a real repair shop.

The system is split into two independent programs — a **Customer Portal** and a **Service Centre (Admin) Dashboard** — that share data through a common file, simulating a real customer-facing app and an admin-facing backend.

---

## Features

### Customer Portal (`CustomerApp.java`)
- **View Available Services** — browse Mobile, Laptop, or both service categories without creating a request
- **Create New Service Request** — enter device details, pick an issue category, and submit; the request is timestamped automatically with today's date and starts as "Pending"
- **Check Request Status** — look up a submitted request by Device ID to see its current status and estimated cost
- **Input validation** — menu input is checked with `readInt()`, which rejects non-numeric entries instead of crashing; text input is trimmed via `readLine()` to avoid stray whitespace breaking Device ID lookups

### Service Centre / Admin Dashboard (`AdminApp.java`)
- **View All Service Requests** — see every request submitted by any customer
- **Search by Customer Name** — filter requests belonging to a specific customer
- **Update Request Status** — move a request through Pending → In Progress → Completed

---

## Requirements

- **Java Development Kit (JDK) 8 or above** (uses `java.time.LocalDate` and `java.time.format.DateTimeFormatter` for automatic date-stamping)
- No external libraries — pure Java, uses only `java.util`, `java.io`, `java.time`, and `java.time.format`
- Works on any OS with a JDK installed (Windows, macOS, Linux)
- Both apps must be run from the **same folder** so they can read/write the shared `requests.txt` file

---

## Project Structure

| File | Role |
|---|---|
| `ServiceModel.java` | Shared classes — `Device`, `Mobile`, `Laptop`, `Issue`, `ServiceRequest`, `DataStore` |
| `CustomerApp.java` | Customer-facing portal |
| `AdminApp.java` | Service Centre / admin dashboard |
| `requests.txt` | Auto-generated data file storing all service requests (created on first run) |

`CustomerApp.java` and `AdminApp.java` both depend on `ServiceModel.java` — all three must stay in the same folder to compile.

---

## How It Works

1. A **customer** runs `CustomerApp`, optionally browses available services, then submits a request. It's appended to `requests.txt` with today's date and "Pending" status.
2. The **Service Centre** runs `AdminApp` independently, reads the same `requests.txt`, and can view, search, or update the status of any request.
3. The customer can re-run `CustomerApp` anytime and check their status using their Device ID.

Because both apps read/write the same file, they behave like two separate terminals connected to a shared database — no direct communication between the programs is needed.

---

## How to Compile and Run

**Compile all files together (once):**
```bash
javac ServiceModel.java CustomerApp.java AdminApp.java
```

**Run the customer portal:**
```bash
java CustomerApp
```

**Run the admin / service centre dashboard:**
```bash
java AdminApp
```

Run both in separate terminal windows to simulate a real customer and admin interacting with the same data at different times.

> **Important:** always run with `java CustomerApp` or `java AdminApp` (no `.java` extension). Running `java CustomerApp.java` triggers Java's single-file source-launch mode, which only loads that one file and will throw `IllegalAccessError` when it tries to use classes from `ServiceModel.java`.

---

## Service Categories

**Mobile**
- Hardware: Screen & Display Issue, Power & Battery Fault, Charging & Port Problem, Audio & Connectivity
- Software: Frequent App Crashes, System Lag & Freezing, Fast Battery Drain, Operating System Errors

**Laptop**
- Hardware: Power & Battery Issues, Heat & Performance Problems, Screen & Input Faults
- Software: Slow Performance, App Crashes & Freezing, Virus & Malware, New OS Install

---

## OOP Concepts Used

- **Abstraction** — `Device` is an abstract base class
- **Inheritance** — `Mobile` and `Laptop` extend `Device`
- **Polymorphism** — `showServiceOptions()` and `estimateCost()` are overridden per device type
- **Encapsulation** — private fields with getters/setters in `Issue` and `ServiceRequest`
- **Interface** — `Serviceable` defines the cost-estimation contract
- **File I/O** — `DataStore` handles persistence and lets two separate programs share state

---

## Known Limitations / Notes

- Cost estimates are fixed values per issue sub-category (not dynamic pricing)
- Each service request currently supports one issue per submission
- Data is stored in plain text (`requests.txt`) with no encryption — fine for a college project, not for production use
- No authentication/login system — anyone running `AdminApp` has full access to all requests
- Dates are captured automatically using the system's current date (`LocalDate.now()`) — no manual entry needed

---

## Possible Future Enhancements

- Multiple issues per service request
- Login system to separate customer and admin access
- GUI version using JavaFX or Swing
- Database backend (MySQL/SQLite) instead of a text file
- Email/SMS notifications when status changes
