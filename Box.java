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
    private boolean shippable;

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
        this.shippable = false;
    }
    public void draw(Graphics g) {
    }
    public String getId() {
        return this.boxID;
    }
    public BoxType getType() {
        return this.type;
    }
    public String getTypeId() {
        for (String bt : ReceivingSystem.getTypes().keySet()) {
            if (ReceivingSystem.getTypes().get(bt).equals(this.type)) {
                return bt;
            }
        }
        return null;
    }
    public Truck getInTruck() {
        return this.inTruck;
    }
    public int getWeight() {
        return this.boxWeight;
    }
    public int getLength() {
        return this.type.getLength();
    }
    public int getWidth() {
        return this.type.getWidth();
    }
    public int getHeight() {
        return this.type.getHeight();
    }
    public int getXPos() {
        return this.x;
    }
    public int getYPos() {
        return this.y;
    }
    public void setInTruck(Truck truck) {
        this.inTruck = truck;
    }
    public void setXPos(int x) {
        this.x = x;
    }
    public void setYPos(int y) {
        this.y = y;
    }
    public boolean getShippable() {
        return this.shippable;
    }
    public void setShippable(boolean shippable) {
        this.shippable = shippable;
    }
}