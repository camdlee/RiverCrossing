package river;

import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class MonsterGameEngine extends AbstractGameEngine{
    private final Item MONSTER1 = Item.ITEM_0;
    private final Item MUNCHKIN1 = Item.ITEM_1;
    private final Item MONSTER2 = Item.ITEM_2;
    private final Item MUNCHKIN2 = Item.ITEM_3;
    private final Item MONSTER3 = Item.ITEM_4;
    private final Item MUNCHKIN3 = Item.ITEM_5;

    public MonsterGameEngine() {
        super();
        gameObjects = new HashMap<>();
        itemList = new ArrayList<>(Item.values().length);

        gameObjects.put(MONSTER1, new GameObject("M1", Location.START));
        gameObjects.put(MUNCHKIN1, new GameObject("K1", Location.START));
        gameObjects.put(MONSTER2, new GameObject("M2", Location.START));
        gameObjects.put(MUNCHKIN2, new GameObject("K2", Location.START));
        gameObjects.put(MONSTER3, new GameObject("M3", Location.START));
        gameObjects.put(MUNCHKIN3, new GameObject("K3", Location.START));

        itemList.add(MONSTER1);
        itemList.add(MUNCHKIN1);
        itemList.add(MONSTER2);
        itemList.add(MUNCHKIN2);
        itemList.add(MONSTER3);
        itemList.add(MUNCHKIN3);

        for(Item item : itemList){
            gameObjects.get(item).setDriver();
            if(gameObjects.get(item).getLabel().contains("M")){
                gameObjects.get(item).setColor(Color.CYAN);
            } else {
                gameObjects.get(item).setColor(Color.GREEN);
            }
        }

    }

    //TODO - mechanics on how to lose is different than FarmerGameEngine
    @Override
    public boolean gameIsLost() {


        // game is lost when monsters outnumber the munchkins
        // however, if objects are on the boat and that boat, that number counts towards the number on that side

        for(Location currentLocation : Location.values()){
            int numMonsters = 0;
            int numMunchkins = 0;

            for (GameObject gameObject : gameObjects.values()) {
                if(gameObject.getLabel().contains("MN")){
                    if (gameObject.getLocation().equals(currentLocation)){
                        numMonsters++;
                    }
                    if (gameObject.getLocation().isOnBoat() && boatLocation.equals(currentLocation)){
                        numMonsters++;
                    }
                } else if (gameObject.getLabel().contains("MK")){
                    if (gameObject.getLocation().equals(currentLocation)){
                        numMunchkins++;
                    }
                    if (gameObject.getLocation().isOnBoat() && boatLocation.equals(currentLocation)){
                        numMunchkins++;
                    }
                }

            }

            if(numMonsters > numMunchkins){
                return true;
            }
        }
        return false;

        // loop through gameObjects and see where all the objects are
//        for(GameObject obj : gameObjects.values()) {
//            if(obj.getLocation().isAtStart() && obj.getLabel().contains("MN")){
//                numMunchkins++;
//            }
//        }

//        if (numMonsters > numMunchkins){
//            return true;
//        }
//
//
//        if (gameObjects.get(MUNCHKIN1).getLocation().isOnBoat()) {
//            return false;
//        }
//        if (gameObjects.get(MUNCHKIN1).getLocation() == gameObjects.get(MUNCHKIN2).getLocation()) {
//            return false;
//        }
//        if (gameObjects.get(MUNCHKIN1).getLocation() == boatLocation) {
//            return false;
//        }
//        if (gameObjects.get(MUNCHKIN1).getLocation() == gameObjects.get(MONSTER2).getLocation()) {
//            return true;
//        }
//        if (gameObjects.get(MUNCHKIN1).getLocation() == gameObjects.get(MONSTER1).getLocation()) {
//            return true;
//        }
//        return false;
    }

    @Override
    public List<Item> getItems() {
        return itemList;
    }
}
