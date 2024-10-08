package river;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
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

    // TODO: goal is to get rid of most of these hardcoded lines. For offset, we'd just want 4 or 5 references at most
    private final int startBaseX = 20;
    private final int startBaseY = 275;

    private final int startBoatX = 140;
    private final int startBoatY = 275;

//    private final int finishBoatX = 550;
//    private final int finishBaseX = 670;

    // Coordinate difference between start and finish locations of items
    private final int itemXCoordDifference = 650;
    private final int boatXCoordDifference = 410;

    //
    int[] dx = { 0, 60, 0, 60 };
    int[] dy = { 0, 0, -60, -60 };

    // Storing all the item rectangles in an array
    private Rectangle[] itemRects = new Rectangle[Item.values().length];
    private Rectangle[] rectsOnBoat = new Rectangle[2];
    private Rectangle item3Rect;
    private Rectangle item2Rect;
    private Rectangle item1Rect;
    private Rectangle item0Rect;
    private Rectangle boatRect;

//    private final Rectangle leftFarmerRect = new Rectangle(80, 215, 50, 50);
//    private final Rectangle leftWolfRect = new Rectangle(20, 215, 50, 50);
//    private final Rectangle leftGooseRect = new Rectangle(20, 275, 50, 50);
//    private final Rectangle leftBeansRect = new Rectangle(80, 275, 50, 50);
//    private final Rectangle leftBoatRect = new Rectangle(140, 275, 110, 50);
//    private final Rectangle leftBoatDriverRect = new Rectangle(140, 215, 50, 50);
//    private final Rectangle leftBoatPassengerRect = new Rectangle(200, 215, 50, 50);
//
//    private final Rectangle rightFarmerRect = new Rectangle(730, 215, 50, 50);
//    private final Rectangle rightWolfRect = new Rectangle(670, 215, 50, 50);
//    private final Rectangle rightGooseRect = new Rectangle(670, 275, 50, 50);
//    private final Rectangle rightBeansRect = new Rectangle(730, 275, 50, 50);
//    private final Rectangle rightBoatRect = new Rectangle(550, 275, 110, 50);
//    private final Rectangle rightBoatDriverRect = new Rectangle(550, 215, 50, 50);
//    private final Rectangle rightBoatPassengerRect = new Rectangle(610, 215, 50, 50);

    private final Rectangle restartButtonRect = new Rectangle(350, 120, 100, 30);

    // ==========================================================
    // Private Fields
    // ==========================================================

    private GameEngine engine; // Model
    private boolean restart = false;

    // ==========================================================
    // Constructor
    // ==========================================================

    public RiverGUI() {

        engine = new GameEngine();
        addMouseListener(this);
    }

    // ==========================================================
    // Paint Methods (View)
    // ==========================================================

    @Override
    public void paintComponent(Graphics g) {

        refreshItemRectangles(); // based on model
        refreshBoatRectangle(); // based on model

        g.setColor(Color.GRAY);
        g.fillRect(0, 0, this.getWidth(), this.getHeight());

        paintItem(g, Item.ITEM_0);
        paintItem(g, Item.ITEM_1);
        paintItem(g, Item.ITEM_2);
        paintItem(g, Item.ITEM_3);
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

//    @Override
//    public void paintComponent(Graphics g) {
//
//        // Paint the background of the window gray
//        g.setColor(Color.GRAY);
//        // the fill rectangle origin point is at 0, 0 (top left corner of window) & fills the entire width and height
//        g.fillRect(0, 0, this.getWidth(), this.getHeight());
//
//        // renders the objects on the left side of the window
//        paintObjectsOnLeft(g);
//        // renders the objects on the right side of the window
//        paintObjectsOnRight(g);
//        // renders the objects on the boat
//        paintObjectsOnBoat(g);
//        // initialize the string message that will be displayed if won or lost
//        String message = "";
//
//        // triggers if game is won or lost
//        if (engine.gameIsLost()) {
//            message = "You Lost!";
//            restart = true;
//        }
//        if (engine.gameIsWon()) {
//            message = "You Won!";
//            restart = true;
//        }
//        paintMessage(message, g);
//        if (restart) {
//            paintRestartButton(g);
//        }
//
//    }

    // calculate the coordinates of each item rectangle and store them in our list
    public void refreshItemRectangles(){
        // looping through the items
        for(Item item : Item.values()){
            // using index gained from ordinal, we can assign each value in the itemRects list with a new rectangle
            int index = item.ordinal();
            itemRects[index] = new Rectangle(startBaseX + dx[index], startBaseY + dy[index], 50, 50);
            // this means that itemRects[0] corresponds with the rectangle for ITEM_0

            // if rectangle is at the start, don't need to edit the coordinates
            // if the rectangle is at the finish, need to
            if(engine.getItemLocation(item).isAtFinish()){
                itemRects[index].setLocation(dx[index]+itemXCoordDifference, dy[index]);
            }

            //if the rectangle is on the boat
            if(engine.getItemLocation(item).isOnBoat()){
                itemRects[index].setLocation(startBoatX, startBoatY);

            }
        }
    }

    // calculate the coordinates of boat rectangle
    public void refreshBoatRectangle(){
        // access boat location from engine
        if(engine.getBoatLocation().isAtStart()){
            boatRect = new Rectangle(startBoatX, startBoatY, 110, 50);
        }
        else if (engine.getBoatLocation().isAtFinish()){
            boatRect = new Rectangle(startBoatX + boatXCoordDifference, startBoatY, 110, 50);
        }
    }

    // paint item should replace paintObjectsOnLeft, paintObjectsOnRight, paintObjectsOnBoat
    // eliminates repeated code used throughout different methods
    // from item i, we can access the item label and color
    public void paintItem(Graphics g, Item i){
        // need to access the coordinates from the list itemRects[]
        Rectangle currentRect = itemRects[i.ordinal()];
        Color currentColor = engine.getItemColor(i);
        String currentLabel = engine.getItemLabel(i);

        // print statement for debugging
//        System.out.println("Item: " + currentLabel);
        // paint rectangle
        paintRectangle(g, currentColor, currentLabel, currentRect);
    }

    // paint boat is strictly for rendering the boat
    public void paintBoat(Graphics g){
        g.setColor(Color.ORANGE);
        g.fillRect(boatRect.x, boatRect.y, boatRect.width, boatRect.height);
//        // depends on location of boat
//        if(engine.getBoatLocation().isAtStart()) {
//            g.fillRect(startBoatX, startBoatY, 110, 50);
//        }
//        else if (engine.getBoatLocation().isAtFinish()) {
//            // new location for the boat
//            int finishBoatX = startBoatX + boatXCoordDifference;
//            g.fillRect(finishBoatX, startBoatY, 110, 50);
//        }
    }

    public void paintRectangle(Graphics g, Color color, String label, Rectangle rect){
        //arguments to paintRectangle are - Graphics, Color, label, and Rectangle
        // creating rectangle
        g.setColor(color);
        g.fillRect(rect.x, rect.y, rect.width, rect.height);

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

    public void paintObjectsOnLeft(Graphics g) {

        if (engine.getItemLocation(Item.ITEM_3).isAtStart()) {
            g.setColor(Color.MAGENTA);
            g.fillRect(80, 215, 50, 50);
        }
        if (engine.getItemLocation(Item.ITEM_2).isAtStart()) {
            g.setColor(Color.CYAN);
            g.fillRect(20, 215, 50, 50);
            paintStringInRectangle("W", 20, 215, 50, 50, g);
        }
        if (engine.getItemLocation(Item.ITEM_1).isAtStart()) {
            g.setColor(Color.CYAN);
            g.fillRect(20, 275, 50, 50);
            paintStringInRectangle("G", 20, 275, 50, 50, g);
        }
        if (engine.getItemLocation(Item.ITEM_0).isAtStart()) {
            g.setColor(Color.CYAN);
            g.fillRect(80, 275, 50, 50);
            paintStringInRectangle("B", 80, 275, 50, 50, g);
        }
    }

    public void paintObjectsOnRight(Graphics g) {

        if (engine.getItemLocation(Item.ITEM_3).isAtFinish()) {
            g.setColor(Color.MAGENTA);
            g.fillRect(730, 215, 50, 50);
        }
        if (engine.getItemLocation(Item.ITEM_2).isAtFinish()) {
            g.setColor(Color.CYAN);
            g.fillRect(670, 215, 50, 50);
            paintStringInRectangle("W", 670, 215, 50, 50, g);
        }
        if (engine.getItemLocation(Item.ITEM_1).isAtFinish()) {
            g.setColor(Color.CYAN);
            g.fillRect(670, 275, 50, 50);
            paintStringInRectangle("G", 670, 275, 50, 50, g);
        }
        if (engine.getItemLocation(Item.ITEM_0).isAtFinish()) {
            g.setColor(Color.CYAN);
            g.fillRect(730, 275, 50, 50);
            paintStringInRectangle("B", 730, 275, 50, 50, g);
        }
    }

    public void paintObjectsOnBoat(Graphics g) {
        if (engine.getBoatLocation().isAtStart()) {
            g.setColor(Color.ORANGE);
            g.fillRect(140, 275, 110, 50);
            if (engine.getItemLocation(Item.ITEM_3).isOnBoat()) {
                g.setColor(Color.MAGENTA);
                g.fillRect(140, 215, 50, 50);
            }
            if (engine.getItemLocation(Item.ITEM_2).isOnBoat()) {
                g.setColor(Color.CYAN);
                g.fillRect(200, 215, 50, 50);
                paintStringInRectangle("W", 200, 215, 50, 50, g);
            } else if (engine.getItemLocation(Item.ITEM_1).isOnBoat()) {
                g.setColor(Color.CYAN);
                g.fillRect(200, 215, 50, 50);
                paintStringInRectangle("G", 200, 215, 50, 50, g);
            } else if (engine.getItemLocation(Item.ITEM_0).isOnBoat()) {
                g.setColor(Color.CYAN);
                g.fillRect(200, 215, 50, 50);
                paintStringInRectangle("B", 200, 215, 50, 50, g);
            }
        }
        if (engine.getBoatLocation().isAtFinish()) {
            g.setColor(Color.ORANGE);
            g.fillRect(550, 275, 110, 50);
            if (engine.getItemLocation(Item.ITEM_3).isOnBoat()) {
                g.setColor(Color.MAGENTA);
                g.fillRect(550, 215, 50, 50);
            }
            if (engine.getItemLocation(Item.ITEM_2).isOnBoat()) {
                g.setColor(Color.CYAN);
                g.fillRect(610, 215, 50, 50);
                paintStringInRectangle("W", 610, 215, 50, 50, g);
            } else if (engine.getItemLocation(Item.ITEM_1).isOnBoat()) {
                g.setColor(Color.CYAN);
                g.fillRect(610, 215, 50, 50);
                paintStringInRectangle("G", 610, 215, 50, 50, g);
            } else if (engine.getItemLocation(Item.ITEM_0).isOnBoat()) {
                g.setColor(Color.CYAN);
                g.fillRect(610, 215, 50, 50);
                paintStringInRectangle("B", 610, 215, 50, 50, g);
            }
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

//    @Override
//    public void mouseClicked(MouseEvent e) {
//        if (item0Rectangle.contains(e.getPoint())) {
//            /* respond to click of Item.ITEM_0 */
//        } else if (item1Rectangle.contains(e.getPoint())) {
//            /* respond to click of Item.ITEM_1 */
//        } else if (item2Rectangle.contains(e.getPoint())) {
//            /* respond to click of Item.ITEM_2 */
//        } else if (item3Rectangle.contains(e.getPoint())) {
//            /* respond to click of Item.ITEM_3 */
//        } else if (boatRectangle.contains(e.getPoint())) {
//            /* respond to click of boat */
//        }
//        repaint();
//    }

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

        if (itemRects[3].contains(e.getPoint())) {
            if (engine.getItemLocation(Item.ITEM_3).isAtStart()) {
                engine.loadBoat(Item.ITEM_3);
            }
        } else if (itemRects[2].contains(e.getPoint())) {
            if (engine.getItemLocation(Item.ITEM_2).isAtStart()) {
                engine.loadBoat(Item.ITEM_2);
            }
        } else if (itemRects[1].contains(e.getPoint())) {
            if (engine.getItemLocation(Item.ITEM_1).isAtStart()) {
                engine.loadBoat(Item.ITEM_1);
            }
        } else if (itemRects[0].contains(e.getPoint())) {
            if (engine.getItemLocation(Item.ITEM_0).isAtStart()) {
                engine.loadBoat(Item.ITEM_0);
            }
        } else if (itemRects[3].contains(e.getPoint())) {
            if (engine.getBoatLocation().isAtStart() && engine.getItemLocation(Item.ITEM_3).isOnBoat()) {
                engine.unloadBoat(Item.ITEM_3);
            }
        }
        // TODO itemRects[0] was originally leftBoatPassengerRect
        else if (itemRects[0].contains(e.getPoint())) {
            if (engine.getBoatLocation().isAtStart()) {
                if (engine.getItemLocation(Item.ITEM_2).isOnBoat()) {
                    engine.unloadBoat(Item.ITEM_2);
                } else if (engine.getItemLocation(Item.ITEM_1).isOnBoat()) {
                    engine.unloadBoat(Item.ITEM_1);
                } else if (engine.getItemLocation(Item.ITEM_0).isOnBoat()) {
                    engine.unloadBoat(Item.ITEM_0);
                }
            }
        } else if (boatRect.contains(e.getPoint())) {
            if (engine.getBoatLocation().isAtStart() && engine.getItemLocation(Item.ITEM_3).isOnBoat()) {
                engine.rowBoat();
            }
        } else if (itemRects[3].contains(e.getPoint())) {
            if (engine.getItemLocation(Item.ITEM_3).isAtFinish()) {
                engine.loadBoat(Item.ITEM_3);
            }
        } else if (itemRects[2].contains(e.getPoint())) {
            if (engine.getItemLocation(Item.ITEM_2).isAtFinish()) {
                engine.loadBoat(Item.ITEM_2);
            }
        } else if (itemRects[1].contains(e.getPoint())) {
            if (engine.getItemLocation(Item.ITEM_1).isAtFinish()) {
                engine.loadBoat(Item.ITEM_1);
            }
        } else if (itemRects[0].contains(e.getPoint())) {
            if (engine.getItemLocation(Item.ITEM_0).isAtFinish()) {
                engine.loadBoat(Item.ITEM_0);
            }
        } else if (itemRects[3].contains(e.getPoint())) {
            if (engine.getBoatLocation().isAtFinish() && engine.getItemLocation(Item.ITEM_3).isOnBoat()) {
                engine.unloadBoat(Item.ITEM_3);
            }
        }
        // TODO itemRects[0] was originally rightBoatPassengerRect
        else if (itemRects[0].contains(e.getPoint())) {
            if (engine.getBoatLocation().isAtFinish()) {
                if (engine.getItemLocation(Item.ITEM_2).isOnBoat()) {
                    engine.unloadBoat(Item.ITEM_2);
                } else if (engine.getItemLocation(Item.ITEM_1).isOnBoat()) {
                    engine.unloadBoat(Item.ITEM_1);
                } else if (engine.getItemLocation(Item.ITEM_0).isOnBoat()) {
                    engine.unloadBoat(Item.ITEM_0);
                }
            }
        } else if (boatRect.contains(e.getPoint())) {
            if (engine.getBoatLocation().isAtFinish() && engine.getItemLocation(Item.ITEM_3).isOnBoat()) {
                engine.rowBoat();
            }
        } else {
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
