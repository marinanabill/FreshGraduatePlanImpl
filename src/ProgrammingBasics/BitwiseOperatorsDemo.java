package ProgrammingBasics;

public class BitwiseOperatorsDemo {

    public static void run() {

        int x = 6; // Unicode = 110
        int y = 4; // Unicode = 100

        System.out.println("x & y = " + (x & y)); // bitwise AND
        System.out.println("x | y = " + (x | y)); // bitwise OR
        System.out.println("x ^ y = " + (x ^ y)); // bitwise XOR
        System.out.println("~x = " + (~x)); // bitwise NOT

        System.out.println("x << 1 = " + (x << 1)); // left shift
        System.out.println("x >> 1 = " + (x >> 1)); // right shift
        System.out.println("x >>> 1 = " + (x >>> 1)); // unsigned right shift
    }
}

