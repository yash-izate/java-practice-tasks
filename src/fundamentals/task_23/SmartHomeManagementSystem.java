/*
 * TASK 01: SMART HOME AUTOMATION SYSTEM
 *
 * Package: fundamentals.task_22
 *
 * Required files:
 * 1. SmartHome.java
 * 2. SmartHomeManagementSystem.java
 *
 * REQUIREMENTS:
 *
 * 1. Create an outer class named SmartHome.
 *
 * 2. Declare these outer-class fields:
 *      - private String homeOwnerName
 *      - private static int totalDevices
 *
 * 3. Create a STATIC nested class named DeviceInfo.
 *      - Store deviceId and deviceName.
 *      - Create a constructor.
 *      - Create a method to display device information.
 *
 * 4. Create a NON-STATIC inner class named Light.
 *      - Store brightnessLevel.
 *      - Implement turnOn() and turnOff().
 *      - Display the homeowner's name when the light is turned on.
 *
 * 5. Create a LOCAL class inside a method named
 *    runSecurityCheck().
 *      - Store a security status.
 *      - Display the security status.
 *
 * 6. Create an interface named DeviceOperation.
 *      - Declare a method operate().
 *
 * 7. Demonstrate an ANONYMOUS INNER CLASS by implementing
 *    DeviceOperation inside the main application.
 *
 * 8. In the main class:
 *      - Create a SmartHome object.
 *      - Create two DeviceInfo objects.
 *      - Create two Light objects.
 *      - Turn lights on and off.
 *      - Execute the security check.
 *      - Demonstrate the anonymous class.
 *
 * CONSTRAINTS:
 *      - Do not create separate top-level classes for the
 *        four nested-class demonstrations.
 *      - Use appropriate access modifiers.
 *      - Demonstrate all four types of nested classes.
 *
 * EVALUATION: 100 MARKS
 */

package fundamentals.task_23;

public class SmartHomeManagementSystem {
    public static void main(String[] args) {

        // outer class
        SmartHome smartHome = new SmartHome("Yash Izate");

        // static class
        SmartHome.DeviceInfo deviceInfo1 = new SmartHome.DeviceInfo(1001, "POCO M2 PRO");

        SmartHome.DeviceInfo deviceInfo2 = new SmartHome.DeviceInfo(1002, "MOTO EDGE 50 FUSION");

        System.out.println(deviceInfo1.displayDeviceInfo());
        System.out.println(deviceInfo2.displayDeviceInfo());


        // inner class
        SmartHome.Light light1 = smartHome.new Light(7);

        SmartHome.Light light2 = smartHome.new Light(10);

        light1.turnOn();
        light1.turnOff();

        light2.turnOn();
        light2.turnOff();

        // local class
        smartHome.runSecurityCheck();

        // interface anonymous class
        DeviceOperation deviceOperation = new DeviceOperation() {
            @Override
            public void operate() {
                System.out.println("Easy to operate!");
            }
        };

        deviceOperation.operate();

    }
}