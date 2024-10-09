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

            String label = item.toString().charAt(0) + "";
            gameObjects.put(item, new GameObject(label, Location.START));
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
        // whatever GameObject is selected on GUI
        GameObject currentObject = gameObjects.get(item);

        // Use counter to verify that other objects are not on boat
        // based on size of map - we are excluding farmer and current object
        int numObjectsNotOnBoat = 0;

        // Code below checks to see what the current object's location is
        // if it is at the same location as the boat
        if (currentObject.getLocation() == boatLocation) {

            //check where the locations of the other objects
            for (GameObject otherObject : gameObjects.values()) {

                if (otherObject != currentObject && otherObject.getLocation() != Location.BOAT){
                    numObjectsNotOnBoat++;
                }
            }
        }

        // if it is true that no other object is on the
        if (numObjectsNotOnBoat >= 2) {
            currentObject.setLocation(Location.BOAT);
        }
    }

    @Override
    public void unloadBoat(Item item) {
        GameObject currentObject = gameObjects.get(item);

        // if statement to change the current location of the object from the boat to wherever the boat is: e.g. START or FINISH
        if(currentObject.getLocation() == Location.BOAT){
            currentObject.setLocation(boatLocation);
        }

    }

    @Override
    public void rowBoat() {
        assert (boatLocation != Location.BOAT);
        for(GameObject gameObject : gameObjects.values()){
            if (gameObject.isDriver() && gameObject.getLocation().isOnBoat()){
                if (boatLocation == Location.START) {
                    boatLocation = Location.FINISH;
                } else {
                    boatLocation = Location.START;
                }
            }
        }
    }

    @Override
    public boolean gameIsWon() {
        for (GameObject gameObject : gameObjects.values()) {
            if(!gameObject.getLocation().isAtFinish()){
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean gameIsLost() {
        return false;
    }

    @Override
    public void resetGame() {
        for(GameObject gameObject : gameObjects.values()){
            gameObject.setLocation(Location.START);
            boatLocation = Location.START;
        }
    }

}
