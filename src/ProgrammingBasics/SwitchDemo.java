package ProgrammingBasics;

public class SwitchDemo {

    public enum Day { 
        MON, 
        TUE, 
        WED, 
        THU, 
        FRI, 
        SAT, 
        SUN 
    }

    public String choiceMessage(int choice) {
        switch (choice) {
            case 1: return "Option 1";
            case 2: return "Option 2";
            default: return "Invalid";
        }
    }

    public String roleMessage(String role) {
        switch (role.toLowerCase()) {
            case "admin": return "Admin";
            case "user": return "User";
            default: return "Unknown";
        }
    }

    public String dayMessage(Day day) {
        switch (day) {
            case SAT:
            case SUN: return "Weekend";
            default: return "Workday";
        }
    }
}
