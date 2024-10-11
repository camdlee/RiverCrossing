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

        Assert.assertEquals("", engine.getItemLabel(FARMER));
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
    public void testGetItemLabels() {
        Assert.assertEquals("", engine.getItemLabel(FARMER));
        Assert.assertEquals("W", engine.getItemLabel(WOLF));
        Assert.assertEquals("G", engine.getItemLabel(GOOSE));
        Assert.assertEquals("B", engine.getItemLabel(BEANS));
    }

    @Test
    public void testGetItemColor() {
        Assert.assertEquals(Color.MAGENTA, engine.getItemColor(FARMER));
        Assert.assertEquals(Color.CYAN, engine.getItemColor(WOLF));
        Assert.assertEquals(Color.CYAN, engine.getItemColor(GOOSE));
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
    public void testGetItemLocation(){
        Assert.assertEquals(Location.START, engine.getItemLocation(FARMER));
        Assert.assertEquals(Location.START, engine.getItemLocation(WOLF));
        Assert.assertEquals(Location.START, engine.getItemLocation(GOOSE));
        Assert.assertEquals(Location.START, engine.getItemLocation(BEANS));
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
        engine.loadBoat(GOOSE);
        engine.loadBoat(FARMER);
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
        Assert.assertEquals(engine.getItemLocation(BEANS), Location.BOAT);
        engine.unloadBoat(BEANS);

        engine.loadBoat(GOOSE);
        Assert.assertEquals(engine.getItemLocation(GOOSE), Location.BOAT);
        engine.unloadBoat(GOOSE);

        engine.loadBoat(FARMER);
        Assert.assertEquals(engine.getItemLocation(FARMER), Location.BOAT);
    }

    @Test
    public void testUnloadBoat(){
        engine.loadBoat(BEANS);
        Assert.assertEquals(engine.getItemLocation(BEANS), Location.BOAT);
        engine.unloadBoat(BEANS);
        Assert.assertEquals(engine.getItemLocation(BEANS), Location.START);

        engine.loadBoat(GOOSE);
        Assert.assertEquals(engine.getItemLocation(GOOSE), Location.BOAT);
        engine.unloadBoat(GOOSE);
        Assert.assertEquals(engine.getItemLocation(GOOSE), Location.START);

        engine.loadBoat(WOLF);
        Assert.assertEquals(engine.getItemLocation(WOLF), Location.BOAT);
        engine.unloadBoat(WOLF);
        Assert.assertEquals(engine.getItemLocation(WOLF), Location.START);

        engine.loadBoat(FARMER);
        Assert.assertEquals(engine.getItemLocation(FARMER), Location.BOAT);
        engine.unloadBoat(FARMER);
        Assert.assertEquals(engine.getItemLocation(FARMER), Location.START);
    }

    @Test
    public void testRowBoat(){
        Assert.assertEquals(engine.getBoatLocation(), Location.START);

        engine.loadBoat(BEANS);
        Assert.assertEquals(engine.getItemLocation(BEANS), Location.BOAT);
        engine.rowBoat();
        Assert.assertEquals(engine.getBoatLocation(), Location.START);

        engine.loadBoat(FARMER);
        engine.rowBoat();
        Assert.assertEquals(engine.getBoatLocation(), Location.FINISH);
    }

    @Test
    public void testMidTransport() {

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
    public void testGameIsWon() {

        engine.loadBoat(GOOSE);
        engine.loadBoat(FARMER);
        engine.rowBoat();

        engine.unloadBoat(GOOSE);
        Assert.assertFalse(engine.gameIsLost());
        Assert.assertFalse(engine.gameIsWon());

        engine.rowBoat();
        Assert.assertFalse(engine.gameIsLost());
        Assert.assertFalse(engine.gameIsWon());

        engine.loadBoat(BEANS);
        engine.rowBoat();
        engine.unloadBoat(BEANS);
        Assert.assertFalse(engine.gameIsLost());
        Assert.assertFalse(engine.gameIsWon());

        engine.loadBoat(GOOSE);
        engine.rowBoat();
        engine.unloadBoat(GOOSE);
        Assert.assertFalse(engine.gameIsLost());
        Assert.assertFalse(engine.gameIsWon());

        engine.loadBoat(WOLF);
        engine.rowBoat();
        engine.unloadBoat(WOLF);
        Assert.assertFalse(engine.gameIsLost());
        Assert.assertFalse(engine.gameIsWon());

        engine.rowBoat();
        Assert.assertFalse(engine.gameIsLost());
        Assert.assertFalse(engine.gameIsWon());

        engine.loadBoat(GOOSE);
        engine.rowBoat();
        engine.unloadBoat(GOOSE);
        Assert.assertFalse(engine.gameIsLost());
        Assert.assertFalse(engine.gameIsWon());

        engine.unloadBoat(FARMER);
        Assert.assertFalse(engine.gameIsLost());
        Assert.assertTrue(engine.gameIsWon());

    }

    @Test
    public void testLosingWolfGooseGame() {
        // transport the goose
        engine.loadBoat(GOOSE);
        engine.loadBoat(FARMER);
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
    public void testLosingBeansGooseGame() {
        engine.loadBoat(WOLF);
        engine.loadBoat(FARMER);
        engine.rowBoat();
        Assert.assertTrue(engine.gameIsLost());
        Assert.assertFalse(engine.gameIsWon());
    }

    @Test
    public void resetGame(){
        engine.setItemLocation(BEANS, Location.FINISH);
        engine.setItemLocation(GOOSE, Location.FINISH);
        engine.setItemLocation(WOLF, Location.FINISH);
        engine.setItemLocation(FARMER, Location.FINISH);

        engine.boatLocation = Location.FINISH;
        Assert.assertEquals(engine.getItemLocation(BEANS), Location.FINISH);
        Assert.assertEquals(engine.getItemLocation(GOOSE), Location.FINISH);
        Assert.assertEquals(engine.getItemLocation(WOLF), Location.FINISH);
        Assert.assertEquals(engine.getItemLocation(FARMER), Location.FINISH);

        engine.loadBoat(GOOSE);
        Assert.assertEquals(engine.numObjectsOnBoat, 1);

        engine.resetGame();

        Assert.assertEquals(engine.getItemLocation(BEANS), Location.START);
        Assert.assertEquals(engine.getItemLocation(GOOSE), Location.START);
        Assert.assertEquals(engine.getItemLocation(WOLF), Location.START);
        Assert.assertEquals(engine.getItemLocation(FARMER), Location.START);
        Assert.assertEquals(engine.getBoatLocation(), Location.START);
        Assert.assertEquals(engine.numObjectsOnBoat, 0);
    }

    @Test
    public void testError() {

        engine.loadBoat(GOOSE);
        engine.rowBoat();
        Assert.assertEquals(Location.START, engine.getBoatLocation());
        engine.unloadBoat(GOOSE);

        engine.loadBoat(FARMER);
        engine.rowBoat();
        // save the state
        Location wolfLoc = engine.getItemLocation(WOLF);
        Location gooseLoc = engine.getItemLocation(GOOSE);
        Location beansLoc = engine.getItemLocation(BEANS);
        Location farmerLoc = engine.getItemLocation(FARMER);

        // This action should do nothing since the wolf is not on the same shore as the
        // boat
        engine.loadBoat(WOLF);

        // check that the state has not changed
        Assert.assertNotSame(engine.boatLocation, engine.getItemLocation(WOLF));
        Assert.assertEquals(gooseLoc, engine.getItemLocation(GOOSE));
        Assert.assertEquals(beansLoc, engine.getItemLocation(BEANS));
        Assert.assertEquals(farmerLoc, engine.getItemLocation(FARMER));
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
