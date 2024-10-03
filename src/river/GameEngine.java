package river;

import java.util.HashMap;
import java.util.Map;

public class GameEngine {

    private final Item BEANS = Item.ITEM_0;
    private final Item GOOSE = Item.ITEM_1;
    private final Item WOLF = Item.ITEM_2;
    private final Item FARMER = Item.ITEM_3;
    private Location boatLocation;
    private final Map<Item, GameObject> gameObjects;

    public GameEngine() {
        gameObjects = new HashMap<>();
        gameObjects.put(WOLF, new GameObject("Wolf", Location.START));
        gameObjects.put(GOOSE, new GameObject("Goose", Location.START));
        gameObjects.put(BEANS, new GameObject("Beans", Location.START));
        gameObjects.put(FARMER, new GameObject("Farmer", Location.START));
        boatLocation = Location.START;
    }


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
        // whatever GameObject is selected on GUI
        GameObject currentObject = gameObjects.get(id);

        boolean noOtherObjectOnBoat = true;

        // Code below checks to see what the current object's location is
        // if it is at the same location as the boat
        if (currentObject.getLocation() == boatLocation){
//            System.out.println(currentObject.getName() + " getting onto the boat");
            currentObject.setLocation(Location.BOAT);
//            if(currentObject != gameObjects.get(FARMER)) {
//                //for any object that's not a farmer, we have to see where the other objects are
//
//            } else{
//                currentObject.setLocation(Location.BOAT);
//            }

//            // need to verify that other objects are not on boat (except for the farmer), run a for each loop to
//            for(GameObject otherObject : gameObjects.values()){
//                if(otherObject != gameObjects.get(FARMER)){
//                    if(otherObject.getLocation() == Location.BOAT) {
//                        noOtherObjectOnBoat = false;
//                        break;
//                    }
//                else{
//                    break;
//                        }
//                }
//            }
//            if(noOtherObjectOnBoat){
//                System.out.println(currentObject.getName() + " getting onto the boat");
//                currentObject.setLocation(Location.BOAT);
//            }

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
