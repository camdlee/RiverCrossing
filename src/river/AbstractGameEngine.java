package river;

import java.awt.*;
import java.util.List;

public abstract class AbstractGameEngine implements GameEngine{
    @Override
    public String getItemLabel(Item item) {
        return "";
    }

    @Override
    public Color getItemColor(Item item) {
        return null;
    }

    @Override
    public boolean getItemIsDriver(Item item) {
        return false;
    }

    @Override
    public Location getItemLocation(Item item) {
        return null;
    }

    @Override
    public void setItemLocation(Item item, Location location) {

    }

    @Override
    public Location getBoatLocation() {
        return null;
    }

    @Override
    public void loadBoat(Item item) {

    }

    @Override
    public void unloadBoat(Item item) {

    }

    @Override
    public void rowBoat() {

    }

    @Override
    public boolean gameIsWon() {
        return false;
    }

    @Override
    public boolean gameIsLost() {
        return false;
    }

    @Override
    public void resetGame() {

    }

}
