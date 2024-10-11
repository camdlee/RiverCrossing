package river;

import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public abstract class AbstractGameEngine implements GameEngine{

    protected Location boatLocation;
    protected Map<Item, GameObject> gameObjects;
    protected List<Item> itemList;
    protected int numObjectsOnBoat = 0;


    public AbstractGameEngine(){
        boatLocation = Location.START;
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

        GameObject currentObject = gameObjects.get(item);

        if (currentObject.getLocation() == boatLocation) {
            if(numObjectsOnBoat < 2){
                currentObject.setLocation(Location.BOAT);
                numObjectsOnBoat++;
            }

        }
    }

    @Override
    public void unloadBoat(Item item) {
        GameObject currentObject = gameObjects.get(item);

        if(currentObject.getLocation().isOnBoat()){
            currentObject.setLocation(boatLocation);
            numObjectsOnBoat--;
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
                System.out.println("New boat location: " + boatLocation);
                break;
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
        for(GameObject currentObject : gameObjects.values()) {
            currentObject.setLocation(Location.START);
        }
        boatLocation = Location.START;
        numObjectsOnBoat = 0;
    }

}
