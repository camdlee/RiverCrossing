package river;

public class GameObject {

    protected String name;
    protected Location location;
    private String sound;
    private boolean isDriver;


    public GameObject(String name, Location location) {
        this.name = name;
        this.location = location;
        this.sound = "";
        this.isDriver = name.equals("Farmer");
    }

    public String getName() {
        return name;
    }

//    public void setName(String name) {
//        this.name = name;
//    }
    
    public Location getLocation() {
        return location;
    }

    public void setLocation(Location loc) {
        this.location = loc;
    }

    public String getSound() {
        return sound;
//        switch (name) {
//        case "Wolf":
//            return "Howl";
//        case "Goose":
//            return "Honk";
//        default:
//            return "";
        }
}
