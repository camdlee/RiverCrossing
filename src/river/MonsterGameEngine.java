package river;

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

        gameObjects.put(MONSTER1, new GameObject("MN1", Location.START));
        gameObjects.put(MUNCHKIN1, new GameObject("MK1", Location.START));
        gameObjects.put(MONSTER2, new GameObject("MN2", Location.START));
        gameObjects.put(MUNCHKIN2, new GameObject("MK2", Location.START));
        gameObjects.put(MONSTER3, new GameObject("MN3", Location.START));
        gameObjects.put(MUNCHKIN3, new GameObject("MK3", Location.START));

        itemList.add(MONSTER1);
        itemList.add(MUNCHKIN1);
        itemList.add(MONSTER2);
        itemList.add(MUNCHKIN2);
        itemList.add(MONSTER3);
        itemList.add(MUNCHKIN3);
    }

    @Override
    public boolean gameIsLost() {

        if (gameObjects.get(MUNCHKIN1).getLocation().isOnBoat()) {
            return false;
        }
        if (gameObjects.get(MUNCHKIN1).getLocation() == gameObjects.get(MUNCHKIN2).getLocation()) {
            return false;
        }
        if (gameObjects.get(MUNCHKIN1).getLocation() == boatLocation) {
            return false;
        }
        if (gameObjects.get(MUNCHKIN1).getLocation() == gameObjects.get(MONSTER2).getLocation()) {
            return true;
        }
        if (gameObjects.get(MUNCHKIN1).getLocation() == gameObjects.get(MONSTER1).getLocation()) {
            return true;
        }
        return false;
    }

    @Override
    public void resetGame() {
        gameObjects.get(MONSTER2).setLocation(Location.START);
        gameObjects.get(MUNCHKIN1).setLocation(Location.START);
        gameObjects.get(MONSTER1).setLocation(Location.START);
        gameObjects.get(MUNCHKIN2).setLocation(Location.START);
        boatLocation = Location.START;
    }

    @Override
    public List<Item> getItems() {
        return itemList;
    }
}
