import java.awt.Graphics;
import java.util.ArrayList;

/**
 * Represents a warehouse that stores boxes and trucks.
 * Maintains the warehouse's identification, dimensions, and collections of assigned boxes and trucks.
 */
public class Warehouse {
    private int warehouseID;
    private int warehouseLength;
    private int warehouseWidth;
    public ArrayList<Box> boxes;
    public ArrayList<Truck> trucks;

    /**
     * Constructs a warehouse with the specified dimensions and ID.
     * Initializes empty lists for boxes and trucks.
     * @param warehouseLength the length of the warehouse
     * @param warehouseWidth the width of the warehouse
     * @param warehouseID the unique identifier of the warehouse
     */
    public Warehouse(int warehouseLength, int warehouseWidth, int warehouseID) {
        this.warehouseID = warehouseID;
        this.warehouseLength = warehouseLength;
        this.warehouseWidth = warehouseWidth;
        this.trucks = new ArrayList<>();
        this.boxes = new ArrayList<>();
    }
    public int getWarehouseID() {
        return this.warehouseID;
    }
    public int getWarehouseLength() {
        return this.warehouseLength;
    }
    public int getWarehouseWidth() {
        return this.warehouseWidth;
    }
    public void draw(Graphics g) {

    }
    public Box findBox(String boxID) {
        for (Box box : boxes) {
            if (box.getBoxID().equals(boxID)) {
                return box;
            }
        }
        return null;
    }
    public Truck findTruck(String truckID) {
        for (Truck truck : trucks) {
            if (truck.getTruckID().equals(truckID)) {
                return truck;
            }
        }
        return null;
    }
    public ArrayList<Box> getBoxes() {
        return this.boxes;
    }
    public ArrayList<Truck> getTrucks() {
        return this.trucks;
    }
}