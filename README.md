🏠 Smart Home Appliance Control System (Java)

A Java-based console application that simulates a smart home management system.
It allows you to control appliances, track their usage, calculate weekly energy consumption, and organize devices room-wise — using Object-Oriented Programming (OOP) principles like:

✔ Interfaces
✔ Inheritance
✔ Polymorphism
✔ Encapsulation
✔ Custom Exceptions
✔ Java Collections Framework

🚀 Features
🔌 Appliance Control

Turn appliances ON / OFF

Check status of any appliance

📝 Usage Tracking

Set daily usage hours (for 7 days)

Calculate weekly energy consumption (kWh)

Display appliance-wise consumption

🏠 Room Management

Automatically track unique rooms using a HashSet

Display appliances grouped by rooms

⚡ Energy Consumption

Formula used:

Units (kWh) = (Wattage × Total Hours) / 1000

❗ Custom Exception Handling

Throws ApplianceNotFoundException for invalid appliance IDs

🧱 OOP Concepts Demonstrated

Interface implementation (Controllable, Searchable)

Inheritance (Light, Fan, AC, Heater extend Appliance)

Polymorphism (parent reference → child object)

Encapsulation with protected attributes

Modular, maintainable class structure

📂 Project Structure
SmartHome/
│
├── Controllable.java
├── Searchable.java
├── Appliance.java
├── Light.java
├── Fan.java
├── AC.java
├── Heater.java
├── ApplianceNotFoundException.java
└── SmartHome.java   ← main program


All classes are kept separate for clarity (you can also keep them in a single file as you currently have).

💡 How It Works
Add Appliances
system.addAppliance("Light", "L1", "Living Room", 60);
system.addAppliance("AC", "AC1", "Bedroom", 1500);

Turn On/Off
system.turnOnAppliance("L1");
system.turnOffAppliance("AC1");

Set Weekly Usage
system.setUsageHours("AC1", 0, 8.0); // Monday
system.setUsageHours("AC1", 1, 8.0); // Tuesday

Display All Appliance Info
system.displayAllAppliances();

📊 Sample Output (Console)
=== All Appliances ===
ID: L1, Type: Light, Room: Living Room, Wattage: 60W, Status: ON
Weekly Consumption: 0.66 units

ID: AC1, Type: AC, Room: Bedroom, Wattage: 1500W, Status: ON
Weekly Consumption: 24.00 units

=== Total Energy Consumption ===
Total: 28.35 units (kWh)

🧪 Concepts You Learn (Great for Academics & Interviews)

Abstraction using base class

Method overriding (polymorphism)

Interface-driven design

Custom exceptions

Collection classes: ArrayList, HashSet

Real-world modeling of smart devices

Clean, structured OOP-based architecture

📘 Future Enhancements

Add scheduling (on/off timers)

Add mobile app / GUI

Add IoT connectivity

Add voice assistant integration

Add monthly energy cost calculator
