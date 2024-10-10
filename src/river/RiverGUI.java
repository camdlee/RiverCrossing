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
    int[] dx = { 0, 60, 0, 60 };
    int[] dy = { 0, 0, -60, -60 };

    private Rectangle boatRect;

    // Map used to associate each item with it's own rectangle
    private Map<Item, Rectangle> itemRectMap = new HashMap<Item, Rectangle>();


    private final Rectangle restartButtonRect = new Rectangle(350, 120, 100, 30);

    // ==========================================================
    // Private Fields
    // ==========================================================

    private FarmerGameEngine engine; // Model
    private boolean restart = false;

    // ==========================================================
    // Constructor
    // ==========================================================

    public RiverGUI() {

        engine = new FarmerGameEngine();
        addMouseListener(this);

        for(Item item : engine.getItems()){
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

        for(Item item : engine.getItems()){
            paintItem(g, item);
        }
        paintBoat(g);

        // if game is over, paint restart buttons
        // initialize the string message that will be displayed if won or lost
        String message = "";
        // triggers if game is won or lost
        if (engine.gameIsLost()) {
            message = "You Lost!";
            restart = true;
        }
        if (engine.gameIsWon()) {
            message = "You Won!";
            restart = true;
        }
        paintMessage(message, g);
        if (restart) {
            paintRestartButton(g);
        }
    }

    // TODO: Implement with 2 seater, not 4 seater offset
    public void refreshItemRectangles(){

        for(Item item : engine.getItems()){

            int index = item.ordinal();
            itemRectMap.get(item).setLocation(startBaseX + dx[index], startBaseY + dy[index]);

            if(engine.getItemLocation(item).isAtFinish()){
                itemRectMap.get(item).setLocation(finishBaseX + dx[index], startBaseY + dy[index]);
            }

            if(engine.getItemLocation(item).isOnBoat()){
                if(engine.getBoatLocation().isAtStart()) {
                    itemRectMap.get(item).setLocation(startBoatX + dx[index], startBoatY - 60 + dy[index]);
                } else {
                    itemRectMap.get(item).setLocation(finishBoatX + dx[index], startBoatY - 60 + dy[index]);
                }
            }
        }
    }

    // function to calculate the coordinates of boat rectangle
    public void refreshBoatRectangle(){
        // access boat location from engine
        if(engine.getBoatLocation().isAtStart()){
            boatRect = new Rectangle(startBoatX, startBoatY, 110, 50);
        }
        else if (engine.getBoatLocation().isAtFinish()){
            boatRect = new Rectangle(finishBoatX, startBoatY, 110, 50);
        }
    }

    // function that paints the rectangle for each item and the text identifier (label)
    public void paintItem(Graphics g, Item i){
        // need to access the coordinates from the list itemRects[]
        Rectangle currentRect = itemRectMap.get(i);
        Color currentColor = engine.getItemColor(i);
        String currentLabel = engine.getItemLabel(i);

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
        if(!label.equalsIgnoreCase(engine.getItemLabel(Item.ITEM_3))){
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

    public void paintRestartButton(Graphics g) {
        g.setColor(Color.BLACK);
        paintBorder(restartButtonRect, 3, g);
        g.setColor(Color.PINK);
        paintRectangle(restartButtonRect, g);
        paintStringInRectangle("Restart", restartButtonRect.x, restartButtonRect.y, restartButtonRect.width,
                restartButtonRect.height, g);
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
            if (this.restartButtonRect.contains(e.getPoint())) {
                engine.resetGame();
                restart = false;
                repaint();
            }
            return;
        }

        for(Item item : engine.getItems()){
            Rectangle itemRect = itemRectMap.get(item);
            if(itemRect.contains(e.getPoint())){
                if(engine.getItemLocation(item).isAtStart() && !engine.getItemLocation(item).isOnBoat()){
                    engine.loadBoat(item);
                }
                else if (engine.getItemLocation(item).isOnBoat()){
                    engine.unloadBoat(item);
                }
                else if (engine.getItemLocation(item).isAtFinish() && !engine.getItemLocation(item).isOnBoat()){
                    engine.loadBoat(item);
                }
                repaint();
                return;
            }
        }
        if (boatRect.contains(e.getPoint())) {

            boolean driverOnBoat = false;
            for(Item item : engine.getItems()){
                if(engine.getItemLocation(item).isOnBoat() && engine.getItemIsDriver(item)){
                    driverOnBoat = true;
                }
            }

            if (engine.getBoatLocation().isAtStart() && driverOnBoat) {
                engine.rowBoat();
            }
            else if (engine.getBoatLocation().isAtFinish() && driverOnBoat) {
                engine.rowBoat();
            }
        }
        else {
            return;
        }
        repaint();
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
