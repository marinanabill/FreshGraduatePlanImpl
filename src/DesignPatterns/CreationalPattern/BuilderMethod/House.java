package DesignPatterns.CreationalPattern.BuilderMethod;

public class House {
    private int rooms;
    private int floors;
    private boolean hasGarage;
    private boolean hasGarden;
    private String material;

    public void setRooms(int rooms) { 
        this.rooms = rooms; 
    }

    public void setFloors(int floors) { 
        this.floors = floors; 
    }

    public void setGarage(boolean hasGarage) { 
        this.hasGarage = hasGarage; 
    }

    public void setGarden(boolean hasGarden) { 
        this.hasGarden = hasGarden; 
    }

    public void setMaterial(String material) { 
        this.material = material; 
    }

    @Override
    public String toString() {
        return "House {" +
                "rooms=" + rooms +
                ", floors=" + floors +
                ", hasGarage=" + hasGarage +
                ", hasGarden=" + hasGarden +
                ", material='" + material + '\'' +
                '}';
    }
}
