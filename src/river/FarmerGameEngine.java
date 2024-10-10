package river;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;


public class FarmerGameEngine extends AbstractGameEngine {

    private final Item BEANS = Item.ITEM_0;
    private final Item GOOSE = Item.ITEM_1;
    private final Item WOLF = Item.ITEM_2;
    private final Item FARMER = Item.ITEM_3;

    public FarmerGameEngine() {
        super();
        gameObjects = new HashMap<>();
        itemList = new ArrayList<>(Item.values().length - 2);
        gameObjects.put(WOLF, new GameObject("W", Location.START));
        gameObjects.put(GOOSE, new GameObject("G", Location.START));
        gameObjects.put(BEANS, new GameObject("B", Location.START));
        gameObjects.put(FARMER, new GameObject("F", Location.START));

        itemList.add(BEANS);
        itemList.add(GOOSE);
        itemList.add(WOLF);
        itemList.add(FARMER);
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
