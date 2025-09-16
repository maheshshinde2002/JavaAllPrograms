package Interface;


interface Device {
    void turnOn();
    void turnOff();
}
class Fan implements Device {
    public void turnOn() {
        System.out.println("Fan is ON");
    }
    public void turnOff() {
        System.out.println("Fan is OFF");
    }
}

class Light implements Device {
    public void turnOn() {
        System.out.println("Light is ON");
    }
    public void turnOff() {
        System.out.println("Light is OFF");
    }
}

class AirConditioner implements Device {
    public void turnOn() {
        System.out.println("Air Conditioner is ON");
    }
    public void turnOff() {
        System.out.println("Air Conditioner is OFF");
    }
}

public class RealTimeUseOfInterface {
    public static void main(String[] args) {
        Device fan = new Fan();
        Device light = new Light();
        Device ac = new AirConditioner();

        fan.turnOn();
        light.turnOn();
        ac.turnOn();

        fan.turnOff();
        light.turnOff();
        ac.turnOff();
    }
}

/*
1. Provides a Common Contract
All smart devices follow the same basic rules (turnOn() and turnOff()).
The Device interface ensures consistency across all device types
This is called standardization.
➡️ If you pass any object of type Device, you are guaranteed it will have turnOn() and turnOff().

2. Achieves Loose Coupling
Your main application (SmartHome) is not tightly dependent on specific classes like Fan, Light, etc.
It only relies on the interface Device.
java
Copy
Edit
Device fan = new Fan(); // Loose coupling
➡️ You can replace Fan with Cooler, Heater, etc., without changing the logic in SmartHome.

3. Supports Polymorphism
You can handle different objects (Fan, Light, AC) using the same reference type (Device).
java
Copy
Edit
Device d;
d = new Light();
d.turnOn();
➡️ This makes your code flexible and dynamic.

4. Open/Closed Principle (SOLID)
Your system is:
✅ Open for extension (you can add new devices like WashingMachine, TV)
❌ Closed for modification (no need to change existing code)

5. Reusability and Scalability
Let’s say you want to build a new feature: "Turn off all devices."
* */
