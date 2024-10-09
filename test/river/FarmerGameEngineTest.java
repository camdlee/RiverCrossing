package river;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class FarmerGameEngineTest {

    private FarmerGameEngine engine;
    private final Item BEANS = Item.ITEM_0;
    private final Item GOOSE = Item.ITEM_1;
    private final Item WOLF = Item.ITEM_2;
    private final Item FARMER = Item.ITEM_3;

    @Before
    public void setUp() throws Exception {
        engine = new FarmerGameEngine();
    }

    @Test
    public void testObjectCallThroughs() {

        Assert.assertEquals("F", engine.getItemLabel(FARMER));
        Assert.assertEquals(Location.START, engine.getItemLocation(FARMER));
        Assert.assertEquals(Color.MAGENTA, engine.getItemColor(FARMER));

        Assert.assertEquals("W", engine.getItemLabel(WOLF));
        Assert.assertEquals(Location.START, engine.getItemLocation(WOLF));
        Assert.assertEquals(Color.CYAN, engine.getItemColor(WOLF));

        Assert.assertEquals("G", engine.getItemLabel(GOOSE));
        Assert.assertEquals(Location.START, engine.getItemLocation(GOOSE));
        Assert.assertEquals(Color.CYAN, engine.getItemColor(GOOSE));

        Assert.assertEquals("B", engine.getItemLabel(BEANS));
        Assert.assertEquals(Location.START, engine.getItemLocation(BEANS));
        Assert.assertEquals(Color.CYAN, engine.getItemColor(BEANS));

    }

    @Test
    public void testGetItemIsDriver(){
        Assert.assertTrue(engine.getItemIsDriver(FARMER));
        Assert.assertFalse(engine.getItemIsDriver(GOOSE));
        Assert.assertFalse(engine.getItemIsDriver(WOLF));
        Assert.assertFalse(engine.getItemIsDriver(BEANS));
    }

    @Test
    public void testSetItemLocation(){
        Assert.assertEquals(Location.START, engine.getItemLocation(BEANS));
        engine.setItemLocation(BEANS, Location.BOAT);
        Assert.assertEquals(Location.BOAT, engine.getItemLocation(BEANS));

        Assert.assertEquals(Location.START, engine.getItemLocation(GOOSE));
        engine.setItemLocation(GOOSE, Location.FINISH);
        Assert.assertEquals(Location.FINISH, engine.getItemLocation(GOOSE));

        Assert.assertEquals(Location.START, engine.getItemLocation(FARMER));
        engine.setItemLocation(FARMER, Location.BOAT);
        Assert.assertEquals(Location.BOAT, engine.getItemLocation(FARMER));
    }

    @Test
    public void testGetBoatLocation(){
        Assert.assertEquals(Location.START, engine.getBoatLocation());

        engine.rowBoat();
        Assert.assertEquals(Location.FINISH, engine.getBoatLocation());
    }

    @Test
    public void testLoadBoat(){
        Assert.assertEquals(Location.START, engine.getItemLocation(BEANS));
        Assert.assertEquals(Location.START, engine.getItemLocation(GOOSE));
        Assert.assertEquals(Location.START, engine.getItemLocation(FARMER));

        engine.loadBoat(BEANS);
        Assert.assertEquals(Location.BOAT, engine.getItemLocation(BEANS));

        engine.loadBoat(FARMER);
        Assert.assertEquals(Location.BOAT, engine.getItemLocation(FARMER));

        engine.loadBoat(WOLF);
        Assert.assertEquals(Location.START, engine.getItemLocation(WOLF));

        engine.loadBoat(GOOSE);
        Assert.assertEquals(Location.START, engine.getItemLocation(GOOSE));
    }

    @Test
    public void testLoadBoatWolf() {
        // test for wolf location = boat location
        Assert.assertEquals(engine.getItemLocation(WOLF), engine.getBoatLocation());

        // load boat with wolf
        engine.loadBoat(WOLF);
        // check for wolf's new location == boat
        Assert.assertEquals(engine.getItemLocation(WOLF), Location.BOAT);

        //No other items can get onto boat EXCEPT farmer
        engine.loadBoat(BEANS);
        Assert.assertNotSame(engine.getItemLocation(BEANS), Location.BOAT);

        engine.loadBoat(GOOSE);
        Assert.assertNotSame(engine.getItemLocation(GOOSE), Location.BOAT);

        engine.loadBoat(FARMER);
        Assert.assertSame(engine.getItemLocation(FARMER), Location.BOAT);
    }


    @Test
    public void testMidTransport() {
        FarmerGameEngine engine = new FarmerGameEngine();
        Assert.assertEquals(Location.START, engine.getItemLocation(GOOSE));

        // load goose onto boat, move boat, unload goose off boat
        engine.loadBoat(GOOSE);
        // check to see if goose is on boat
        Assert.assertEquals(Location.BOAT, engine.getItemLocation(GOOSE));

        engine.transport(GOOSE);
        engine.unloadBoat(GOOSE);

        // goose should be at finish
        Assert.assertEquals(Location.FINISH, engine.getItemLocation(GOOSE));
    }

    @Test
    public void testWinningGame() {

        FarmerGameEngine engine = new FarmerGameEngine();

        // transport the goose
        engine.loadBoat(GOOSE);
        engine.loadBoat(FARMER);
        engine.rowBoat();
//        System.out.println(engine.getItemLocation(FARMER));
        engine.unloadBoat(GOOSE);
        Assert.assertFalse(engine.gameIsLost());
        Assert.assertFalse(engine.gameIsWon());
//        System.out.println(engine.getItemLocation(FARMER));
        // go back alone
        engine.rowBoat();
        Assert.assertFalse(engine.gameIsLost());
        Assert.assertFalse(engine.gameIsWon());

        engine.loadBoat(BEANS);
        engine.rowBoat();
        engine.unloadBoat(BEANS);
        Assert.assertFalse(engine.gameIsLost());
        Assert.assertFalse(engine.gameIsWon());
//        System.out.println(engine.getItemLocation(FARMER));
        //load goose back onto boat
        engine.loadBoat(GOOSE);
        engine.rowBoat();
        engine.unloadBoat(GOOSE);
        Assert.assertFalse(engine.gameIsLost());
        Assert.assertFalse(engine.gameIsWon());
//        System.out.println(engine.getItemLocation(FARMER));
        //load wolf onto boat
        engine.loadBoat(WOLF);
        engine.rowBoat();
        engine.unloadBoat(WOLF);
        Assert.assertFalse(engine.gameIsLost());
        Assert.assertFalse(engine.gameIsWon());
//        System.out.println(engine.getItemLocation(FARMER));
        // go back alone
        engine.rowBoat();
        Assert.assertFalse(engine.gameIsLost());
        Assert.assertFalse(engine.gameIsWon());
//        System.out.println(engine.getItemLocation(FARMER));
        //load goose back onto boat
        engine.loadBoat(GOOSE);
        engine.rowBoat();
        engine.unloadBoat(GOOSE);
        Assert.assertFalse(engine.gameIsLost());
        Assert.assertFalse(engine.gameIsWon());

//        System.out.println(engine.getItemLocation(BEANS));
//        System.out.println(engine.getItemLocation(GOOSE));
//        System.out.println(engine.getItemLocation(WOLF));
//        System.out.println(engine.getItemLocation(FARMER));

        // unload farmer
        engine.unloadBoat(FARMER);
        Assert.assertFalse(engine.gameIsLost());
        Assert.assertTrue(engine.gameIsWon());

    }

    @Test
    public void testLosingGame() {

        FarmerGameEngine engine = new FarmerGameEngine();

        // transport the goose
        engine.loadBoat(GOOSE);
        engine.rowBoat();
        engine.unloadBoat(GOOSE);
        Assert.assertFalse(engine.gameIsLost());
        Assert.assertFalse(engine.gameIsWon());

        engine.rowBoat();
        Assert.assertFalse(engine.gameIsLost());
        Assert.assertFalse(engine.gameIsWon());

        engine.loadBoat(WOLF);
        engine.rowBoat();
        engine.unloadBoat(WOLF);

        engine.rowBoat();
        Assert.assertTrue(engine.gameIsLost());

    }

    @Test
    public void testError() {

        FarmerGameEngine engine = new FarmerGameEngine();

        // transport the goose
        engine.loadBoat(GOOSE);
        engine.rowBoat();
        engine.unloadBoat(GOOSE);
        Assert.assertFalse(engine.gameIsLost());
        Assert.assertFalse(engine.gameIsWon());

        // save the state
        Location topLoc = engine.getItemLocation(WOLF);
        Location midLoc = engine.getItemLocation(GOOSE);
        Location bottomLoc = engine.getItemLocation(BEANS);
        Location playerLoc = engine.getItemLocation(FARMER);

        // This action should do nothing since the wolf is not on the same shore as the
        // boat
        engine.loadBoat(WOLF);

        // check that the state has not changed
        Assert.assertEquals(topLoc, engine.getItemLocation(WOLF));
        Assert.assertEquals(midLoc, engine.getItemLocation(GOOSE));
        Assert.assertEquals(bottomLoc, engine.getItemLocation(BEANS));
        Assert.assertEquals(playerLoc, engine.getItemLocation(FARMER));
    }

    @Test
    public void testGetItems(){
        List<Item> itemListCopy = new ArrayList<Item>(4);
        itemListCopy.add(BEANS);
        itemListCopy.add(GOOSE);
        itemListCopy.add(WOLF);
        itemListCopy.add(FARMER);

        Assert.assertEquals(itemListCopy, engine.getItems() );
    }
}
