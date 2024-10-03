package river;

import java.util.HashMap;
import java.util.Map;

public class GameEngine {

    public enum Item {
        WOLF, GOOSE, BEANS, FARMER;
    }

//    private GameObject WOLF;
//    private GameObject GOOSE;
//    private GameObject BEANS;
//    private GameObject FARMER;
    private Location boatLocation;
    private Map<Item, GameObject> gameObjects;

    public GameEngine() {
        gameObjects = new HashMap<>();
        gameObjects.put(Item.WOLF, new GameObject("Wolf", Location.START));
        gameObjects.put(Item.GOOSE, new GameObject("Goose", Location.START));
        gameObjects.put(Item.BEANS, new GameObject("Beans", Location.START));
        gameObjects.put(Item.FARMER, new GameObject("Farmer", Location.START));
        boatLocation = Location.START;
    }

    // TODO: Change the method names getName, getLocation, and getSound to getItemName,
    //  getItemLocation, and getItemSound. This will make it clear that these methods
    //  just call through to the game object getters.

    public String getItemName(Item id) {
        return gameObjects.get(id).getName();
//        switch (id) {
//        case WOLF:
//            return WOLF.getName();
//        case GOOSE:
//            return GOOSE.getName();
//        case BEANS:
//            return BEANS.getName();
//        default:
//            return FARMER.getName();
//        }
    }

    public Location getItemLocation(Item id) {
        return gameObjects.get(id).getLocation();
//        switch (id) {
//        case WOLF:
//            return WOLF.getLocation();
//        case GOOSE:
//            return GOOSE.getLocation();
//        case BEANS:
//            return BEANS.getLocation();
//        default:
//            return FARMER.getLocation();
//        }
    }

    public String getItemSound(Item id) {
        return gameObjects.get(id).getSound();
//        switch (id) {
//        case WOLF:
//            return WOLF.getSound();
//        case GOOSE:
//            return GOOSE.getSound();
//        case BEANS:
//            return BEANS.getSound();
//        default:
//            return FARMER.getSound();
//        }
    }

    public Location getBoatLocation() {
        return boatLocation;
    }

    public void loadBoat(Item id) {
        // whatever GameObject is selected from map
//        GameObject currentObject = gameObjects.get(id);

        // need to first verify if it's location is set to

        // Code below checks to see what the current object's location is
        // if it is on the boat, it can only true if the other objects are not on the boat

        switch (id) {
        case WOLF:
            if (gameObjects.get(Item.WOLF).getLocation() == boatLocation && gameObjects.get(Item.GOOSE).getLocation() != Location.BOAT
                    && gameObjects.get(Item.BEANS).getLocation() != Location.BOAT) {
                gameObjects.get(Item.WOLF).setLocation(Location.BOAT);
            }
            break;
        case GOOSE:
            if (gameObjects.get(Item.GOOSE).getLocation() == boatLocation && gameObjects.get(Item.WOLF).getLocation() != Location.BOAT
                    && gameObjects.get(Item.BEANS).getLocation() != Location.BOAT) {
                gameObjects.get(Item.GOOSE).setLocation(Location.BOAT);
            }
            break;
        case BEANS:
            if (gameObjects.get(Item.BEANS).getLocation() == boatLocation && gameObjects.get(Item.WOLF).getLocation() != Location.BOAT
                    && gameObjects.get(Item.GOOSE).getLocation() != Location.BOAT) {
                gameObjects.get(Item.BEANS).setLocation(Location.BOAT);
            }
            break;
        case FARMER:
            if (gameObjects.get(Item.FARMER).getLocation() == boatLocation) {
                gameObjects.get(Item.FARMER).setLocation(Location.BOAT);
            }
        default: // do nothing
        }
    }

    //TODO: Write a helper method called transport that takes an item. The method should
    // transport the item from one side of the river to the other. Use it to simplify
    // some of the test cases in which an item is transported.
    public void transport(Item id){
        // takes in a game object
        GameObject currentObject = gameObjects.get(id);

        if(currentObject.getLocation() == Location.BOAT && boatLocation == Location.START){
            boatLocation = Location.FINISH;
        } else if(currentObject.getLocation() == Location.BOAT && boatLocation == Location.FINISH){
            boatLocation = Location.START;
        }

    }

    public void unloadBoat(Item id) {


        switch (id) {
        case WOLF:
            if (gameObjects.get(Item.WOLF).getLocation() == Location.BOAT) {
                gameObjects.get(Item.WOLF).setLocation(boatLocation);
            }
            break;
        case GOOSE:
            if (gameObjects.get(Item.GOOSE).getLocation() == Location.BOAT) {
                gameObjects.get(Item.GOOSE).setLocation(boatLocation);
            }
            break;
        case BEANS:
            if (gameObjects.get(Item.BEANS).getLocation() == Location.BOAT) {
                gameObjects.get(Item.BEANS).setLocation(boatLocation);
            }
            break;
        case FARMER:
            if (gameObjects.get(Item.FARMER).getLocation() == Location.BOAT) {
                gameObjects.get(Item.FARMER).setLocation(boatLocation);
            }
        default: // do nothing
        }
    }

    public void rowBoat() {
        assert (boatLocation != Location.BOAT);
        if (boatLocation == Location.START) {
            boatLocation = Location.FINISH;
        } else {
            boatLocation = Location.START;
        }
    }

    public boolean gameIsWon() {
        return gameObjects.get(Item.WOLF).getLocation() == Location.FINISH && gameObjects.get(Item.GOOSE).getLocation() == Location.FINISH
                && gameObjects.get(Item.BEANS).getLocation() == Location.FINISH && gameObjects.get(Item.FARMER).getLocation() == Location.FINISH;
    }

    public boolean gameIsLost() {
        if (gameObjects.get(Item.GOOSE).getLocation() == Location.BOAT) {
            return false;
        }
        if (gameObjects.get(Item.GOOSE).getLocation() == gameObjects.get(Item.FARMER).getLocation()) {
            return false;
        }
        if (gameObjects.get(Item.GOOSE).getLocation() == boatLocation) {
            return false;
        }
        if (gameObjects.get(Item.GOOSE).getLocation() == gameObjects.get(Item.WOLF).getLocation()) {
            return true;
        }
        if (gameObjects.get(Item.GOOSE).getLocation() == gameObjects.get(Item.BEANS).getLocation()) {
            return true;
        }
        return false;
    }

    public void resetGame() {
        gameObjects.get(Item.WOLF).setLocation(Location.START);
        gameObjects.get(Item.GOOSE).setLocation(Location.START);
        gameObjects.get(Item.BEANS).setLocation(Location.START);
        gameObjects.get(Item.FARMER).setLocation(Location.START);
        boatLocation = Location.START;
    }

}
