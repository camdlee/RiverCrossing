package river;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JFrame;
import javax.swing.JPanel;

/**
 * Graphical interface for the River application
 * 
 * @author Gregory Kulczycki
 */
public class RiverGUI extends JPanel implements MouseListener {

    // ==========================================================
    // Fields (hotspots)
    // ==========================================================

    private final int startBaseX = 20;
    private final int startBaseY = 275;

    private final int startBoatX = 140;
    private final int startBoatY = 275;

    private final int finishBoatX = 550;
    private final int finishBaseX = 670;

//    // Coordinate difference between start and finish locations of items
//    private final int itemXCoordDifference = 650;
//    private final int boatXCoordDifference = 410;

    //
    int[] dx = { 0, 60, 0, 60, 0, 60 };
    int[] dy = { 0, 0, -60, -60, -120, -120 };

    private Rectangle boatRect;

    // Map used to associate each item with it's own rectangle
    private Map<Item, Rectangle> itemRectMap = new HashMap<Item, Rectangle>();


    private final Rectangle farmerGameButtonRect = new Rectangle(275, 120, 100, 30);
    private final Rectangle monsterGameButtonRect = new Rectangle(425, 120, 100, 30);

    // ==========================================================
    // Private Fields
    // ==========================================================

    private AbstractGameEngine currentGameEngine;
//    private FarmerGameEngine engine; // Model
    private boolean restart = false;

    // ==========================================================
    // Constructor
    // ==========================================================

    public RiverGUI() {

        currentGameEngine = new FarmerGameEngine();
        addMouseListener(this);
        for(Item item : currentGameEngine.getItems()){
            int index = item.ordinal();
            itemRectMap.put(item, new Rectangle(startBaseX + dx[index], startBaseY + dy[index], 50, 50));
        }

    }

    // ==========================================================
    // Paint Methods (View)
    // ==========================================================

    @Override
    public void paintComponent(Graphics g) {

        // calculates locations for all items and boat
        refreshItemRectangles(); // based on model
        refreshBoatRectangle(); // based on model

        // establishes the color and size of the background
        g.setColor(Color.GRAY);
        g.fillRect(0, 0, this.getWidth(), this.getHeight());

        for(Item item : currentGameEngine.getItems()){
            paintItem(g, item);
        }
        paintBoat(g);

        // if game is over, paint restart buttons
        // initialize the string message that will be displayed if won or lost
        String message = "";
        // triggers if game is won or lost
        if (currentGameEngine.gameIsLost()) {
            message = "You Lost!";
            restart = true;
        }
        if (currentGameEngine.gameIsWon()) {
            message = "You Won!";
            restart = true;
        }
        if (restart) {
            message += "\n Choose a new game.";
            paintFarmerGameButton(g);
            paintMonsterGameButton(g);
        }
        paintMessage(message, g);
    }

    public void refreshItemRectangles(){

        for(Item item : currentGameEngine.getItems()){

            int index = item.ordinal();
            itemRectMap.get(item).setLocation(startBaseX + dx[index], startBaseY + dy[index]);

            if(currentGameEngine.getItemLocation(item).isAtFinish()){
                itemRectMap.get(item).setLocation(finishBaseX + dx[index], startBaseY + dy[index]);
            }

            //TODO - Revise 2 seater implementation
            if(currentGameEngine.getItemLocation(item).isOnBoat()){

                int boatOffsetX = (currentGameEngine.numObjectsOnBoat-1) * 60;
                int boatOffsetY = -60;
                if(currentGameEngine.getBoatLocation().isAtStart()) {
                    itemRectMap.get(item).setLocation(startBoatX + boatOffsetX, startBoatY + boatOffsetY);
                } else {
                    itemRectMap.get(item).setLocation(finishBoatX + boatOffsetX, startBoatY + boatOffsetY);
                }
            }
        }
    }

    // function to calculate the coordinates of boat rectangle
    public void refreshBoatRectangle(){
        // access boat location from currentGameEngine
        if(currentGameEngine.getBoatLocation().isAtStart()){
            boatRect = new Rectangle(startBoatX, startBoatY, 110, 50);
        }
        else if (currentGameEngine.getBoatLocation().isAtFinish()){
            boatRect = new Rectangle(finishBoatX, startBoatY, 110, 50);
        }
    }

    // function that paints the rectangle for each item and the text identifier (label)
    public void paintItem(Graphics g, Item i){
        // need to access the coordinates from the list itemRects[]
        Rectangle currentRect = itemRectMap.get(i);
        Color currentColor = currentGameEngine.getItemColor(i);
        String currentLabel = currentGameEngine.getItemLabel(i);

        paintRectangle(g, currentColor, currentLabel, currentRect);
    }

    // function that paints the boat
    public void paintBoat(Graphics g){
        g.setColor(Color.ORANGE);
        g.fillRect(boatRect.x, boatRect.y, boatRect.width, boatRect.height);
    }

    // function that paints any rectangle (items and restart button)
    public void paintRectangle(Graphics g, Color color, String label, Rectangle rect){

        // set color, set origin point of rect, set size of rect
        g.setColor(color);
        g.fillRect(rect.x, rect.y, rect.width, rect.height);

        // Driver does not need string label, color is different
        // Conditional checks if the current item is not
        // TODO: refactor to not use label - should depend on isDriver()
        if(!label.equalsIgnoreCase(currentGameEngine.getItemLabel(Item.ITEM_3))){
            // adding string character to inside of rectangle
            g.setColor(Color.BLACK);
            String labelFirstChar = String.valueOf(label.charAt(0));

            int fontSize = (rect.height >= 40) ? 36 : 18;
            g.setFont(new Font("Verdana", Font.BOLD, fontSize));
            FontMetrics fm = g.getFontMetrics();
            int strXCoord = rect.x + rect.width / 2 - fm.stringWidth(labelFirstChar) / 2;
            int strYCoord = rect.y + rect.height / 2 + fontSize / 2 - 4;
            // print statement for debugging
//            System.out.println("Current Location: x= " + strXCoord + ", y= " + strYCoord);
            g.drawString(labelFirstChar, strXCoord, strYCoord);
        }
    }

    public void paintStringInRectangle(String str, int x, int y, int width, int height, Graphics g) {
        g.setColor(Color.BLACK);
        int fontSize = (height >= 40) ? 36 : 18;
        g.setFont(new Font("Verdana", Font.BOLD, fontSize));
        FontMetrics fm = g.getFontMetrics();
        int strXCoord = x + width / 2 - fm.stringWidth(str) / 2;
        int strYCoord = y + height / 2 + fontSize / 2 - 4;
        g.drawString(str, strXCoord, strYCoord);
    }

    public void paintMessage(String message, Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Verdana", Font.BOLD, 36));
        FontMetrics fm = g.getFontMetrics();
        int strXCoord = 400 - fm.stringWidth(message) / 2;
        int strYCoord = 100;
        g.drawString(message, strXCoord, strYCoord);
    }

    public void paintFarmerGameButton(Graphics g) {
        g.setColor(Color.BLACK);
        paintBorder(farmerGameButtonRect, 3, g);
        g.setColor(Color.PINK);
        paintRectangle(farmerGameButtonRect, g);
        paintStringInRectangle("Farmer", farmerGameButtonRect.x, farmerGameButtonRect.y, farmerGameButtonRect.width,
                farmerGameButtonRect.height, g);
    }

    public void paintMonsterGameButton(Graphics g) {
        g.setColor(Color.BLACK);
        paintBorder(monsterGameButtonRect, 3, g);
        g.setColor(Color.PINK);
        paintRectangle(monsterGameButtonRect, g);
        paintStringInRectangle("Monster", monsterGameButtonRect.x, monsterGameButtonRect.y, monsterGameButtonRect.width,
                monsterGameButtonRect.height, g);
    }

    public void paintBorder(Rectangle r, int thickness, Graphics g) {
        g.fillRect(r.x - thickness, r.y - thickness, r.width + (2 * thickness), r.height + (2 * thickness));
    }

    public void paintRectangle(Rectangle r, Graphics g) {
        g.fillRect(r.x, r.y, r.width, r.height);
    }

    // ==========================================================
    // Startup Methods
    // ==========================================================

    /**
     * Create the GUI and show it. For thread safety, this method should be invoked
     * from the event-dispatching thread.
     */
    private static void createAndShowGUI() {

        // Create and set up the window
        JFrame frame = new JFrame("RiverCrossing");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create and set up the content pane
        RiverGUI newContentPane = new RiverGUI();
        newContentPane.setOpaque(true);
        frame.setContentPane(newContentPane);

        // Display the window
        frame.setSize(800, 600);
        frame.setVisible(true);
    }

    public static void main(String[] args) {

        // Schedule a job for the event-dispatching thread:
        // creating and showing this application's GUI.
        javax.swing.SwingUtilities.invokeLater(RiverGUI::createAndShowGUI);
    }

    // ==========================================================
    // MouseListener Methods (Controller)
    // ==========================================================

    @Override
    public void mouseClicked(MouseEvent e) {

        if (restart) {
            if (this.farmerGameButtonRect.contains(e.getPoint())) {
                currentGameEngine.resetGame();
                restart = false;
                initializeItemRectMap();
                repaint();
            }
            if(this.monsterGameButtonRect.contains(e.getPoint())){
                currentGameEngine = new MonsterGameEngine();
                restart = false;
                initializeItemRectMap();
                repaint();
            }
            return;
        }

        for(Item item : currentGameEngine.getItems()){
            Rectangle itemRect = itemRectMap.get(item);
            if(itemRect.contains(e.getPoint())){
                if(currentGameEngine.getItemLocation(item).isAtStart() && !currentGameEngine.getItemLocation(item).isOnBoat()){
                    currentGameEngine.loadBoat(item);
                }
                else if (currentGameEngine.getItemLocation(item).isOnBoat()){
                    currentGameEngine.unloadBoat(item);
                }
                else if (currentGameEngine.getItemLocation(item).isAtFinish() && !currentGameEngine.getItemLocation(item).isOnBoat()){
                    currentGameEngine.loadBoat(item);
                }
                repaint();
                return;
            }
        }
        if (boatRect.contains(e.getPoint())) {

            boolean driverOnBoat = false;
            for(Item item : currentGameEngine.getItems()){
                if(currentGameEngine.getItemLocation(item).isOnBoat() && currentGameEngine.getItemIsDriver(item)){
                    driverOnBoat = true;
                }
            }

            if (currentGameEngine.getBoatLocation().isAtStart() && driverOnBoat) {
                currentGameEngine.rowBoat();
            }
            else if (currentGameEngine.getBoatLocation().isAtFinish() && driverOnBoat) {
                currentGameEngine.rowBoat();
            }
        }
        else {
            return;
        }
        repaint();
    }


    private void initializeItemRectMap() {
        itemRectMap.clear();
        for(Item item : currentGameEngine.getItems()){
            int index = item.ordinal();
            itemRectMap.put(item, new Rectangle(startBaseX + dx[index], startBaseY + dy[index], 50, 50));
        }
    }
    // ----------------------------------------------------------
    // None of these methods will be used
    // ----------------------------------------------------------

    @Override
    public void mousePressed(MouseEvent e) {
        //
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        //
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        //
    }

    @Override
    public void mouseExited(MouseEvent e) {
        //
    }
}
