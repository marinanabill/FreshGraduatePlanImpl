package DesignPatterns.CreationalPattern.BuilderMethod;

public class WoodenHouseBuilder implements HouseBuilder {

    private House house = new House();

    @Override
    public void buildRooms() {
        house.setRooms(3);
    }

    @Override
    public void buildFloors() {
        house.setFloors(1);
    }

    @Override
    public void buildGarage() {
        house.setGarage(false);
    }

    @Override
    public void buildGarden() {
        house.setGarden(true);
    }

    @Override
    public void buildMaterial() {
        house.setMaterial("Wood");
    }

    @Override
    public House getHouse() {
        return house;
    }
}
