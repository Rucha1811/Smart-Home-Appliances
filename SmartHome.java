import java.util.*;

// Interface for controlling appliances
interface Controllable {
    void turnOn();
    void turnOff();
    String getStatus();
}

// Interface for searching appliances
interface Searchable {
    boolean matchesId(String id);
    void displayDetails();
}

// Custom exception
class ApplianceNotFoundException extends Exception {
    ApplianceNotFoundException(String msg) {
        super(msg);
    }
}

// Base class for appliances
class Appliance implements Controllable, Searchable {
    protected String id;
    protected String type;
    protected String room;
    protected int wattage;
    protected boolean isOn;
    protected double[] weeklyHours; // 7 days
    
    Appliance(String id, String type, String room, int wattage) {
        this.id = id;
        this.type = type;
        this.room = room;
        this.wattage = wattage;
        this.isOn = false;
        this.weeklyHours = new double[7];
    }
    
    public void turnOn() {
        isOn = true;
    }
    
    public void turnOff() {
        isOn = false;
    }
    
    public String getStatus() {
        return isOn ? "ON" : "OFF";
    }
    
    public boolean matchesId(String id) {
        return this.id.equals(id);
    }
    
    public void displayDetails() {
        System.out.println("ID: " + id + ", Type: " + type + ", Room: " + room + 
                          ", Wattage: " + wattage + "W, Status: " + getStatus());
    }
    
    public void setDailyHours(int day, double hours) {
        if (day >= 0 && day < 7) {
            weeklyHours[day] = hours;
        }
    }
    
    public double calculateWeeklyConsumption() {
        double totalHours = 0;
        for (double hours : weeklyHours) {
            totalHours += hours;
        }
        return (wattage * totalHours) / 1000.0; // Convert to units (kWh)
    }
}

// Light subclass
class Light extends Appliance {
    Light(String id, String room, int wattage) {
        super(id, "Light", room, wattage);
    }
}

// AC subclass
class AC extends Appliance {
    AC(String id, String room, int wattage) {
        super(id, "AC", room, wattage);
    }
}

// Fan subclass
class Fan extends Appliance {
    Fan(String id, String room, int wattage) {
        super(id, "Fan", room, wattage);
    }
}

// Heater subclass
class Heater extends Appliance {
    Heater(String id, String room, int wattage) {
        super(id, "Heater", room, wattage);
    }
}

// Main control system
public class SmartHome {
    private ArrayList<Appliance> appliances;
    private HashSet<String> rooms;
    
    SmartHome() {
        appliances = new ArrayList<>();
        rooms = new HashSet<>();
    }
    
    void addAppliance(String type, String id, String room, int wattage) {
        Appliance app = null;
        if (type.equalsIgnoreCase("Light")) {
            app = new Light(id, room, wattage);
        } else if (type.equalsIgnoreCase("AC")) {
            app = new AC(id, room, wattage);
        } else if (type.equalsIgnoreCase("Fan")) {
            app = new Fan(id, room, wattage);
        } else if (type.equalsIgnoreCase("Heater")) {
            app = new Heater(id, room, wattage);
        }
        
        if (app != null) {
            appliances.add(app);
            rooms.add(room);
            System.out.println("Appliance added successfully!");
        }
    }
    
    void turnOnAppliance(String id) throws ApplianceNotFoundException {
        Appliance app = findAppliance(id);
        if (app != null) {
            app.turnOn();
            System.out.println("Appliance " + id + " turned ON");
        } else {
            throw new ApplianceNotFoundException("Appliance with ID " + id + " not found");
        }
    }
    
    void turnOffAppliance(String id) throws ApplianceNotFoundException {
        Appliance app = findAppliance(id);
        if (app != null) {
            app.turnOff();
            System.out.println("Appliance " + id + " turned OFF");
        } else {
            throw new ApplianceNotFoundException("Appliance with ID " + id + " not found");
        }
    }
    
    void setUsageHours(String id, int day, double hours) throws ApplianceNotFoundException {
        Appliance app = findAppliance(id);
        if (app != null) {
            app.setDailyHours(day, hours);
            System.out.println("Usage hours updated");
        } else {
            throw new ApplianceNotFoundException("Appliance with ID " + id + " not found");
        }
    }
    
    Appliance findAppliance(String id) {
        for (Appliance app : appliances) {
            if (app.matchesId(id)) {
                return app;
            }
        }
        return null;
    }
    
    void displayAllAppliances() {
        System.out.println("\n=== All Appliances ===");
        for (Appliance app : appliances) {
            app.displayDetails();
            System.out.println("Weekly Consumption: " + app.calculateWeeklyConsumption() + " units");
            System.out.println();
        }
    }
    
    double calculateTotalConsumption() {
        double total = 0;
        for (Appliance app : appliances) {
            total += app.calculateWeeklyConsumption();
        }
        return total;
    }
    
    void displayRooms() {
        System.out.println("\n=== Rooms ===");
        for (String room : rooms) {
            System.out.println(room);
        }
    }
    
    public static void main(String[] args) {
        SmartHome system = new SmartHome();
        Scanner sc = new Scanner(System.in);
        
        System.out.println("=== Smart Home Appliance Control System ===\n");
        
        // Add some appliances
        system.addAppliance("Light", "L1", "Living Room", 60);
        system.addAppliance("AC", "AC1", "Bedroom", 1500);
        system.addAppliance("Fan", "F1", "Bedroom", 75);
        system.addAppliance("Heater", "H1", "Living Room", 2000);
        
        // Set usage hours for a week (example)
        try {
            system.setUsageHours("L1", 0, 5.0);  // Monday
            system.setUsageHours("L1", 1, 6.0);  // Tuesday
            system.setUsageHours("AC1", 0, 8.0);
            system.setUsageHours("AC1", 1, 8.0);
            system.setUsageHours("F1", 0, 4.0);
            system.setUsageHours("H1", 0, 3.0);
        } catch (ApplianceNotFoundException e) {
            System.out.println(e.getMessage());
        }
        
        // Turn on some appliances
        try {
            system.turnOnAppliance("L1");
            system.turnOnAppliance("AC1");
            system.turnOffAppliance("F1");
        } catch (ApplianceNotFoundException e) {
            System.out.println(e.getMessage());
        }
        
        // Display all information
        system.displayAllAppliances();
        system.displayRooms();
        
        double total = system.calculateTotalConsumption();
        System.out.println("\n=== Total Energy Consumption ===");
        System.out.println("Total: " + total + " units (kWh)");
        
        sc.close();
    }
}




