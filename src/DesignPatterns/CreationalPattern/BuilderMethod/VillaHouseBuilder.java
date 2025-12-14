package DesignPatterns.CreationalPattern.BuilderMethod;

public class VillaHouseBuilder implements HouseBuilder {

    private House house = new House();

    @Override
    public void buildRooms() {
        house.setRooms(6);
    }

    @Override
    public void buildFloors() {
        house.setFloors(2);
    }

    @Override
    public void buildGarage() {
        house.setGarage(true);
    }

    @Override
    public void buildGarden() {
        house.setGarden(true);
    }

    @Override
    public void buildMaterial() {
        house.setMaterial("Concrete");
    }

    @Override
    public House getHouse() {
        return house;
    }
}
