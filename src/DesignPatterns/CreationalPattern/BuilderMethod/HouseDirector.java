package DesignPatterns.CreationalPattern.BuilderMethod;

public class HouseDirector {

    private HouseBuilder builder;

    public HouseDirector(HouseBuilder builder) {
        this.builder = builder;
    }

    public House constructHouse() {
        builder.buildRooms();
        builder.buildFloors();
        builder.buildGarage();
        builder.buildGarden();
        builder.buildMaterial();

        return builder.getHouse();
    }
}
