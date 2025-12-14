package ProgrammingBasics;

public class LogicalOperatorsDemo {

    public static boolean print(String msg) {
        System.out.println(msg);
        return true;
    }

    public static void run() {

        boolean result1 = false && print("This will NOT run");
        boolean result2 = false & print("This WILL run");

        System.out.println("false && print result: " + result1);
        System.out.println("false & print result: " + result2);
    }
}