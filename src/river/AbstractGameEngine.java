package river;

import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public abstract class AbstractGameEngine implements GameEngine{

    private Location boatLocation;
    private final Map<Item, GameObject> gameObjects;
    private final List<Item> itemList;


    public AbstractGameEngine(){
        boatLocation = Location.START;
        gameObjects = new HashMap<>();
        itemList = new ArrayList<>(Item.values().length);

        for(Item item : Item.values()){
            itemList.add(item);

            //TODO add string label to gameobject
            gameObjects.put(item, new GameObject("", Location.START));
        }
    }

    @Override
    public String getItemLabel(Item item) {
        return gameObjects.get(item).getLabel();
    }

    @Override
    public Color getItemColor(Item item) {
        return gameObjects.get(item).getColor();

    }

    @Override
    public boolean getItemIsDriver(Item item) {
        return gameObjects.get(item).isDriver();
    }

    @Override
    public Location getItemLocation(Item item) {
        return gameObjects.get(item).getLocation();
    }

    @Override
    public void setItemLocation(Item item, Location location) {
        gameObjects.get(item).setLocation(location);
    }

    @Override
    public Location getBoatLocation() {
        return boatLocation;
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
