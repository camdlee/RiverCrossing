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
        this.color = Color.CYAN;
        this.isDriver = false;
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

    public void setColor(Color color) {
        this.color = color;
    }

    public boolean isDriver() {
        return isDriver;
    }

    public void setDriver() {
        this.isDriver = true;
        this.color = Color.MAGENTA;
    }
}
