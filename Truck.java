import java.awt.Graphics;
import java.util.ArrayList;

/**
 * Represents a truck that can transport boxes.
 * Stores the truck's dimensions, maximum weight capacity, current total weight, identification, and assigned boxes.
 */
public class Truck {
    private String truckID;
    private int truckLength;
    private int truckWidth;
    private int maxWeight;
    private int totalWeight;
    private ArrayList<Box> boxes;
    private int truckHeight;

    /**
     * Constructs a truck with the specified dimensions, weight capacity, and identification. 
     * Initializes its total weight to zero and creates an empty list of boxes.
     * @param truckLength the length of the truck
     * @param truckWidth the width of the truck
     * @param maxWeight the maximum weight the truck can carry
     * @param truckHeight the height of the truck
     * @param truckID the unique identifier of the truck
     */
    public Truck(int truckLength, int truckWidth, int maxWeight, int truckHeight, String truckID) {
        this.truckID = truckID;
        this.truckLength = truckLength;
        this.truckWidth = truckWidth;
        this.maxWeight = maxWeight;
        this.totalWeight = 0;
        this.truckHeight = truckHeight;
        this.boxes = new ArrayList<>();
    }
    public void draw(Graphics g) {

    }
    public String getTruckID() {
        return this.truckID;
    }
    public int getTruckLength() {
        return this.truckLength;
    }
    public int getTruckWidth() {
        return this.truckWidth;
    }
    public int getMaxWeight() {
        return this.maxWeight;
    }
    public int getTotalWeight() {
        return this.totalWeight;
    }
    public int getTruckHeight() {
        return this.truckHeight;
    }
    public ArrayList<Box> getBoxes() {
        return this.boxes;
    }
    public boolean canFit(Box box) {
        //check if the box can fit in the truck based on dimensions and weight
        if (box != null && box.getType() != null
                && box.getType().getHeight() <= this.truckHeight
                && box.getType().getLength() <= this.truckLength
                && box.getType().getWidth() <= this.truckWidth
                && box.getBoxWeight() <= maxWeight - totalWeight) {
            return true;
        }
        return false;
    }
    public void addBox(Box box) {
        if (!canFit(box) || box.getInTruck() != null) return;
        this.boxes.add(box);
        this.totalWeight += box.getBoxWeight();
        box.setInTruck(this);
    }
    public void removeBox(Box box) {
        if (!this.boxes.remove(box)) return;
        this.totalWeight -= box.getBoxWeight();
        box.setInTruck(null);
    }

}
