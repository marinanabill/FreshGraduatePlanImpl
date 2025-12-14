package DesignPatterns.CreationalPattern.BuilderMethod;

public class Demo {
    public static void main(String[] args) {

        HouseDirector woodenDirector =
                new HouseDirector(new WoodenHouseBuilder());

        House woodenHouse = woodenDirector.constructHouse();
        System.out.println("Wooden House: " + woodenHouse);


        HouseDirector villaDirector =
                new HouseDirector(new VillaHouseBuilder());

        House villaHouse = villaDirector.constructHouse();
        System.out.println("Villa House: " + villaHouse);
    }
}
