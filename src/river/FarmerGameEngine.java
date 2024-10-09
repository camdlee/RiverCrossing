package river;

import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FarmerGameEngine extends AbstractGameEngine{

    private final Item BEANS = Item.ITEM_0;
    private final Item GOOSE = Item.ITEM_1;
    private final Item WOLF = Item.ITEM_2;
    private final Item FARMER = Item.ITEM_3;
    private Location boatLocation;
    private final Map<Item, GameObject> gameObjects;
    private final List<Item> itemList;

    public FarmerGameEngine() {
        boatLocation = Location.START;
        gameObjects = new HashMap<>();
        itemList = new ArrayList<>(Item.values().length);

//        for(Item item : Item.values()){
//            itemList.add(item);
//            String label = item.toString().charAt(0) + "";
//            System.out.println(label);
//            gameObjects.put(item, new GameObject(label, Location.START));
//        }
        gameObjects.put(WOLF, new GameObject("W", Location.START));
        gameObjects.put(GOOSE, new GameObject("G", Location.START));
        gameObjects.put(BEANS, new GameObject("B", Location.START));
        gameObjects.put(FARMER, new GameObject("F", Location.START));

        itemList.add(BEANS);
        itemList.add(GOOSE);
        itemList.add(WOLF);
        itemList.add(FARMER);
    }

    // only two methods

    @Override
    public String getItemLabel(Item id) {
        return gameObjects.get(id).getLabel();
    }
    @Override
    public Location getItemLocation(Item id) {
        return gameObjects.get(id).getLocation();
    }
    @Override
    public Color getItemColor(Item id) {
        return gameObjects.get(id).getColor();
    }
    @Override
    public boolean getItemIsDriver(Item id) { return gameObjects.get(id).isDriver(); }
    @Override
    public Location getBoatLocation() { return boatLocation; }
    @Override
    public void setItemLocation(Item id, Location loc) { gameObjects.get(id).setLocation(loc); }

    @Override
    public void loadBoat(Item id) {
        // whatever GameObject is selected on GUI
        GameObject currentObject = gameObjects.get(id);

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

    public void transport(Item id){

        GameObject currentObject = gameObjects.get(id);

        if(currentObject.getLocation() == Location.BOAT && boatLocation == Location.START){
            boatLocation = Location.FINISH;
        } else if(currentObject.getLocation() == Location.BOAT && boatLocation == Location.FINISH){
            boatLocation = Location.START;
        }

    }
    @Override
    public void unloadBoat(Item id) {

        GameObject currentObject = gameObjects.get(id);

        // if statement to change the current location of the object from the boat to wherever the boat is: e.g. START or FINISH
        if(currentObject.getLocation() == Location.BOAT){
            currentObject.setLocation(boatLocation);
        }

    }
    @Override
    public void rowBoat() {
        assert (boatLocation != Location.BOAT);
        if(gameObjects.get(FARMER).getLocation().isOnBoat()){
            if (boatLocation == Location.START) {
                boatLocation = Location.FINISH;
            } else {
                boatLocation = Location.START;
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
//        return gameObjects.get(WOLF).getLocation().isAtFinish() && gameObjects.get(GOOSE).getLocation().isAtFinish()
//                && gameObjects.get(BEANS).getLocation().isAtFinish() && gameObjects.get(FARMER).getLocation().isAtFinish();
    }
    @Override
    public boolean gameIsLost() {
        if (gameObjects.get(GOOSE).getLocation().isOnBoat()) {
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

    @Override
    public void resetGame() {
        gameObjects.get(WOLF).setLocation(Location.START);
        gameObjects.get(GOOSE).setLocation(Location.START);
        gameObjects.get(BEANS).setLocation(Location.START);
        gameObjects.get(FARMER).setLocation(Location.START);
        boatLocation = Location.START;
    }

    @Override
    public List<Item> getItems() {
        return itemList;
    }

}
