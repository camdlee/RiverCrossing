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

    @Override
    public boolean gameIsLost() {

        // game is lost when monsters outnumber the munchkins
        // however, if objects are on the boat and that boat, that number counts towards the number on that side
        // boat location adds to
        int numMonstersOnLeft = 0, numMunchkinsOnLeft = 0;
        int numMonstersOnRight = 0, numMunchkinsOnRight = 0;


        // loop through gameObjects to see all their locations
        for(Item item : itemList){

            if(gameObjects.get(item).getLocation().isAtStart()){
                if(gameObjects.get(item).getLabel().contains("M")){
                    numMonstersOnLeft++;
                }
                if(gameObjects.get(item).getLabel().contains("K")){
                    numMunchkinsOnLeft++;
                }
            }
            if(gameObjects.get(item).getLocation().isOnBoat() && boatLocation.equals(Location.START)){
                if(gameObjects.get(item).getLabel().contains("M")){
                    numMonstersOnLeft++;
                }
                if(gameObjects.get(item).getLabel().contains("K")){
                    numMunchkinsOnLeft++;
                }
            }
            if(gameObjects.get(item).getLocation().isAtFinish()){
                if(gameObjects.get(item).getLabel().contains("M")){
                    numMonstersOnRight++;
                }
                if(gameObjects.get(item).getLabel().contains("K")){
                    numMunchkinsOnRight++;
                }
            }
            if(gameObjects.get(item).getLocation().isOnBoat() && boatLocation.equals(Location.FINISH)){
                if(gameObjects.get(item).getLabel().contains("M")){
                    numMonstersOnRight++;
                }
                if(gameObjects.get(item).getLabel().contains("K")){
                    numMunchkinsOnRight++;
                }
            }
        }
        if(numMonstersOnLeft > numMunchkinsOnLeft && numMunchkinsOnLeft > 0){
            return true;
        }
        if(numMonstersOnRight > numMunchkinsOnRight && numMunchkinsOnRight > 0){
            return true;
        }
        return false;
    }

    @Override
    public List<Item> getItems() {
        return itemList;
    }
}
