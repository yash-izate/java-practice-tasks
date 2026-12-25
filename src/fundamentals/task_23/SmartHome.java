package fundamentals.task_23;

public class SmartHome {
    private final String homeOwnerName;
    private static int totalDevices;

    public SmartHome(String homeOwnerName) {
        this.homeOwnerName = homeOwnerName;
    }

    public static int getTotalDevices() {
        return totalDevices;
    }

    static class DeviceInfo {
        private int deviceId;
        private String deviceName;

        public DeviceInfo(int deviceId, String deviceName) {
            this.deviceId = deviceId;
            this.deviceName = deviceName;
            totalDevices++;
        }

        public String displayDeviceInfo() {
            return "Device Id: " + deviceId + "\n" + "Device Name: " + deviceName + "\n";
        }
    }

    public class Light {
        private int brightnessLevel;

        public Light(int brightnessLevel) {
            this.brightnessLevel = brightnessLevel;
        }

        public void turnOn() {
            System.out.println("Light Turned On!");
            System.out.println("Homeowner's Name: " + homeOwnerName);
            System.out.println("Brightness Level: " + brightnessLevel);
        }

        public void turnOff() {
            System.out.println("Light Turned Off!");
        }
    }

    public void runSecurityCheck() {
        class Security {
            private boolean securityStatus;

            public Security(boolean securityStatus) {
                this.securityStatus = securityStatus;
            }

            public void displaySecurityStatus() {
                if (securityStatus) {
                    System.out.println("Security Status Ok!");
                } else  {
                    System.out.println("Security Status Compromised!");
                }
            }
        }
        Security security = new Security(true);
        security.displaySecurityStatus();
    }

}