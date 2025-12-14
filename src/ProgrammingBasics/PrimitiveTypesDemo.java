package ProgrammingBasics;

public class PrimitiveTypesDemo {

    public static void run() {

        byte age = 20;               // 1 byte
        short year = 2025;           // 2 bytes
        int salary = 15000;          // 4 bytes
        long population = 8_000_000_000L; // 8 bytes

        float temperature = 36.6f;
        double price = 99.99;

        char grade = 'A';
        boolean isActive = true;


        System.out.println("Age (byte): " + age);
        System.out.println("Year (short): " + year);
        System.out.println("Salary (int): " + salary);
        System.out.println("Population (long): " + population);
        System.out.println("Temperature (float): " + temperature);
        System.out.println("Price (double): " + price);
        System.out.println("Grade (char): " + grade);
        System.out.println("Is Active (boolean): " + isActive);
    }
}
