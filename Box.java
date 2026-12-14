import java.awt.Graphics;

/**
 * Represents an individual box that is received into a warehouse.
 * Stores the box's identification, type, weight, position, and the truck it is assigned to.
 */
public class Box {
    private String boxID;
    private BoxType type;
    private int boxWeight;
    private int x;
    private int y;
    private Truck inTruck;

    /**
     * Constructs a new box with the specified identification, type, and weight.
     * @param boxID the unique identifier of the box
     * @param type the type of box, including its dimensions
     * @param boxWeight the weight of the box
     */
    public Box(String boxID, BoxType type, int boxWeight) {
        this.boxID = boxID;
        this.type = type;
        this.boxWeight = boxWeight;
    }
    public void draw(Graphics g) {
    }
    public String getBoxID() {
        return this.boxID;
    }
    public BoxType getType() {
        return this.type;
    }
    public Truck getInTruck() {
        return this.inTruck;
    }
    public int getBoxWeight() {
        return this.boxWeight;
    }
    public int getX() {
        return this.x;
    }
    public int getY() {
        return this.y;
    }
    public void setInTruck(Truck truck) {
        this.inTruck = truck;
    }
    public void setX(int x) {
        this.x = x;
    }
    public void setY(int y) {
        this.y = y;
    }
}