package river;

import java.awt.*;

public class GameObject {

    protected String label;
    protected Location location;
    private Color color;
    private boolean isDriver;


    public GameObject(String label, Location location) {
        this.label = label;
        this.location = location;
        if(label.equalsIgnoreCase("farmer")){
            this.isDriver = true;
        }
        if(label.equalsIgnoreCase("farmer")) {
            this.color = Color.MAGENTA;
        }else {
            this.color = Color.CYAN;
        }
    }

    public String getLabel() {
        return label;
    }

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location loc) {
        this.location = loc;
    }

    public Color getColor() {
        return color;
        }

    public boolean isDriver() {
        return isDriver;
    }
}
