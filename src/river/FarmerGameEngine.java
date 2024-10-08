package river;

import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class FarmerGameEngine {

    private final Item BEANS = Item.ITEM_0;
    private final Item GOOSE = Item.ITEM_1;
    private final Item WOLF = Item.ITEM_2;
    private final Item FARMER = Item.ITEM_3;
    private Location boatLocation;
    private final Map<Item, GameObject> gameObjects;

    public FarmerGameEngine() {
        gameObjects = new HashMap<>();
        gameObjects.put(WOLF, new GameObject("Wolf", Location.START));
        gameObjects.put(GOOSE, new GameObject("Goose", Location.START));
        gameObjects.put(BEANS, new GameObject("Beans", Location.START));
        gameObjects.put(FARMER, new GameObject("Farmer", Location.START));
        boatLocation = Location.START;
    }


    public String getItemLabel(Item id) {
        return gameObjects.get(id).getLabel();
    }

    public Location getItemLocation(Item id) {
        return gameObjects.get(id).getLocation();
    }

    public Color getItemColor(Item id) {
        return gameObjects.get(id).getColor();
    }

    public boolean getItemIsDriver(Item id) { return gameObjects.get(id).isDriver(); }

    public Location getBoatLocation() {
        return boatLocation;
    }

    public void loadBoat(Item id) {
        // whatever GameObject is selected on GUI
        GameObject currentObject = gameObjects.get(id);

//        case WOLF:
//                if (gameObjects.get(WOLF).getLocation() == boatLocation && gameObjects.get(GOOSE).getLocation() != Location.BOAT
//                        && gameObjects.get(BEANS).getLocation() != Location.BOAT) {
//                    gameObjects.get(WOLF).setLocation(Location.BOAT);
//                }
//                break;
        // break down of code:
        // when we get to the current object
        // first check the location, if the location of the current object matches the boat location == true
        // also need to check other gameObject's location, as long as every other object EXCEPT the farmer is NOT on the boat
        // then the current object can be moved to the boat

        // need a boolean statement to tell us is other objects are on the boat
        boolean noOtherObjectOnBoat = false;

        // Use counter to verify that other objects are not on boat
        // based on size of map - we are excluding farmer and current object
        int numObjectsNotOnBoat = 0;

        // Code below checks to see what the current object's location is
        // if it is at the same location as the boat
        if (currentObject.getLocation() == boatLocation) {
//            System.out.println("Current Object: " + currentObject.getLabel());
//            System.out.println("Current Location: " + currentObject.getLocation());
            //check where the locations of the other objects
            for (GameObject otherObject : gameObjects.values()) {
//                System.out.println("Checking other object: " + otherObject.getLabel());
//                System.out.println("Current Location: " + otherObject.getLocation());
                // exception for farmer, because the boat needs the farmer to be on
                if (!otherObject.isDriver() && otherObject != currentObject && otherObject.getLocation() != Location.BOAT){
                    numObjectsNotOnBoat++;
                }
            }
        }

        // if it is true that no other object is on the
        if (numObjectsNotOnBoat >= (gameObjects.size()-2)) {
            currentObject.setLocation(Location.BOAT);
        } else if(currentObject.isDriver()) {
            currentObject.setLocation(Location.BOAT);
        }
    }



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
