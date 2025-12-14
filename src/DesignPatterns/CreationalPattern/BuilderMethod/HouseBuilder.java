package DesignPatterns.CreationalPattern.BuilderMethod;

public interface HouseBuilder {

    void buildRooms();
    void buildFloors();
    void buildGarage();
    void buildGarden();
    void buildMaterial();

    House getHouse(); // Return the final product
}
