package river;

import java.util.HashMap;
import java.util.Map;

public class GameEngine {

    private Item BEANS = Item.ITEM_0;
    private Item GOOSE = Item.ITEM_1;
    private Item WOLF = Item.ITEM_2;
    private Item FARMER = Item.ITEM_3;
    private Location boatLocation;
    private Map<Item, GameObject> gameObjects;

    public GameEngine() {
        gameObjects = new HashMap<>();
        gameObjects.put(WOLF, new GameObject("Wolf", Location.START));
        gameObjects.put(GOOSE, new GameObject("Goose", Location.START));
        gameObjects.put(BEANS, new GameObject("Beans", Location.START));
        gameObjects.put(FARMER, new GameObject("Farmer", Location.START));
        boatLocation = Location.START;
    }

    // TODO: Change the method names getName, getLocation, and getSound to getItemName,
    //  getItemLocation, and getItemSound. This will make it clear that these methods
    //  just call through to the game object getters.

    public String getItemName(Item id) {
        return gameObjects.get(id).getName();
    }

    public Location getItemLocation(Item id) {
        return gameObjects.get(id).getLocation();
    }

    public String getItemSound(Item id) {
        return gameObjects.get(id).getSound();
    }

    public Location getBoatLocation() {
        return boatLocation;
    }

    public void loadBoat(Item id) {
        // whatever GameObject is selected from map
//        GameObject currentObject = gameObjects.get(id);
//
//        // need to first verify if it's location is set to
//        boolean noOtherObjectOnBoat = true;
//
//        // Code below checks to see what the current object's location is
//        // if it is on the boat, it can only true if the other objects are not on the boat
//        if (currentObject.getLocation() == boatLocation){
//            // need to verify that other objects are not on boat, run a for each loop to
//            for( GameObject otherObject : gameObjects.values()){
//                if (otherObject.getLocation() == Location.BOAT){
//                    noOtherObjectOnBoat = false;
//                    break;
//                }
//            }
//            if(noOtherObjectOnBoat){
//                currentObject.setLocation(Location.BOAT);
//            }
//
//        }


        switch (id) {
            case ITEM_2:
            // checks 1) if wolf's location is the same as the boat (START or FINISH) 2) if the Goose and Bean are also not on the boat
            // if both are true then the wolf can move onto the boat
            if (gameObjects.get(WOLF).getLocation() == boatLocation && gameObjects.get(GOOSE).getLocation() != Location.BOAT
                    && gameObjects.get(BEANS).getLocation() != Location.BOAT) {
                gameObjects.get(WOLF).setLocation(Location.BOAT);
            }
            break;
        case ITEM_1:
            if (gameObjects.get(GOOSE).getLocation() == boatLocation && gameObjects.get(WOLF).getLocation() != Location.BOAT
                    && gameObjects.get(BEANS).getLocation() != Location.BOAT) {
                gameObjects.get(GOOSE).setLocation(Location.BOAT);
            }
            break;
        case ITEM_0:
            if (gameObjects.get(BEANS).getLocation() == boatLocation && gameObjects.get(WOLF).getLocation() != Location.BOAT
                    && gameObjects.get(GOOSE).getLocation() != Location.BOAT) {
                gameObjects.get(BEANS).setLocation(Location.BOAT);
            }
            break;
        case ITEM_3:
            if (gameObjects.get(FARMER).getLocation() == boatLocation) {
                gameObjects.get(FARMER).setLocation(Location.BOAT);
            }
        default: // do nothing
        }
    }

    //TODO: Write a helper method called transport that takes an item. The method should
    // transport the item from one side of the river to the other. Use it to simplify
    // some of the test cases in which an item is transported.
    public void transport(Item id){

        GameObject currentObject = gameObjects.get(id);

        if(currentObject.getLocation() == Location.BOAT && boatLocation == Location.START){
            boatLocation = Location.FINISH;
        } else if(currentObject.getLocation() == Location.BOAT && boatLocation == Location.FINISH){
            boatLocation = Location.START;
        }

    }

    public void unloadBoat(Item id) {

        GameObject currentObject = gameObjects.get(id);

        // if statement to change the current location of the object from the boat to wherever the boat is: e.g. START or FINISH
        if(currentObject.getLocation() == Location.BOAT){
            currentObject.setLocation(boatLocation);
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
        return gameObjects.get(WOLF).getLocation() == Location.FINISH && gameObjects.get(GOOSE).getLocation() == Location.FINISH
                && gameObjects.get(BEANS).getLocation() == Location.FINISH && gameObjects.get(FARMER).getLocation() == Location.FINISH;
    }

    public boolean gameIsLost() {
        if (gameObjects.get(GOOSE).getLocation() == Location.BOAT) {
            return false;
        }
        if (gameObjects.get(GOOSE).getLocation() == gameObjects.get(FARMER).getLocation()) {
            return false;
        }
        if (gameObjects.get(GOOSE).getLocation() == boatLocation) {
            return false;
        }
        if (gameObjects.get(GOOSE).getLocation() == gameObjects.get(WOLF).getLocation()) {
            return true;
        }
        if (gameObjects.get(GOOSE).getLocation() == gameObjects.get(BEANS).getLocation()) {
            return true;
        }
        return false;
    }

    public void resetGame() {
        gameObjects.get(WOLF).setLocation(Location.START);
        gameObjects.get(GOOSE).setLocation(Location.START);
        gameObjects.get(BEANS).setLocation(Location.START);
        gameObjects.get(FARMER).setLocation(Location.START);
        boatLocation = Location.START;
    }

}
