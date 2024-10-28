package river;

import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;


public class ScoutGameEngine extends AbstractGameEngine {

    private final Item BEAVER_1 = Item.ITEM_0;
    private final Item BEAVER_2 = Item.ITEM_1;
    private final Item BEAVER_3 = Item.ITEM_2;
    private final Item EXPLORER_1 = Item.ITEM_3;
    private final Item EXPLORER_2 = Item.ITEM_4;

    public ScoutGameEngine() {
        super();
        gameObjects = new HashMap<>();
        itemList = new ArrayList<>(Item.values().length - 1);
        gameObjects.put(BEAVER_1, new GameObject("B1", Location.START));
        gameObjects.put(BEAVER_2, new GameObject("B2", Location.START));
        gameObjects.put(BEAVER_3, new GameObject("B3", Location.START));
        gameObjects.put(EXPLORER_1, new GameObject("E1", Location.START));
        gameObjects.put(EXPLORER_2, new GameObject("E2", Location.START));

        itemList.add(BEAVER_1);
        itemList.add(BEAVER_2);
        itemList.add(BEAVER_3);
        itemList.add(EXPLORER_1);
        itemList.add(EXPLORER_2);

        for(Item item : itemList){
            gameObjects.get(item).setDriver();
            if(gameObjects.get(item).getLabel().contains("B")){
                gameObjects.get(item).setColor(Color.PINK);
            } else {
                gameObjects.get(item).setColor(Color.WHITE);
            }
        }
    }

    @Override
    public void loadBoat(Item item) {
        GameObject currentObject = gameObjects.get(item);

        if (currentObject.getLocation() != boatLocation) return;
        if (currentObject.getLabel().contains("B")){
            int numOfBeavers = 0;
            for (GameObject gameObject : gameObjects.values()) {
                if (gameObject.getLabel().contains("E") && gameObject.getLocation().isOnBoat()){
                    return;
                } else if (gameObject.getLocation().isOnBoat()) {
                    numOfBeavers++;
                }
            }

            if (numOfBeavers <= 1) {
                currentObject.setLocation(Location.BOAT);
                numObjectsOnBoat++;
            }
        }
        if (currentObject.getLabel().contains("E") && numObjectsOnBoat == 0){
            currentObject.setLocation(Location.BOAT);
            numObjectsOnBoat++;
        }
    }

    @Override
    public List<Item> getItems() {
        return itemList;
    }

}
