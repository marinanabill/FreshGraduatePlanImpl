package ProgrammingBasics;

public class UnaryOperatorsDemo {

    public static void run() {

        int x = 10;

        System.out.println("x: " + x);
        System.out.println("Unary plus (+x): " + (+x));
        System.out.println("Unary minus (-x): " + (-x));

        int y = -x;
        System.out.println("Negated value stored in y: " + y);

        int preInc = ++x;
        int postInc = y++;

        System.out.println("Pre-increment (++x): " + preInc);
        System.out.println("Post-increment (y++): old: " + postInc + ", new y: " + y);
    }
}