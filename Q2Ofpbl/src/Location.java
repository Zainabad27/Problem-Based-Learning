public class Location {
    private String name;
    float DistanceInKM;
    String Position;  // south,west,east,north

    public Location(String name, float DistanceInKM, String Position) {

        this.name = name;
        this.DistanceInKM = DistanceInKM;
        this.Position = Position;
    }


    public String getName() {

        return name;
    }

}
