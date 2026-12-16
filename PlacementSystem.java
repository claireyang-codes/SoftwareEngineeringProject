/*
Placement System for Warehouses
Ethan Oh, Baron Yuan
December 15, 2026
Greedy-based heuristic considered by box density and floor area
*/

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class PlacementSystem {
    private ArrayList<Warehouse> warehouses;
    private HashMap<Box, Truck> forcedBoxes;
    private HashSet<Box> unplaceable;
    private ReceivingSystem receiving;

    public PlacementSystem(ReceivingSystem receiving) {
        this.receiving = receiving;
        this.warehouses = receiving.getWarehouses();
        this.forcedBoxes = new HashMap<>();
        this.unplaceable = new HashSet<>();
    }

    public void placeBoxes() {
        ArrayList<Box> forcedList = new ArrayList<>(forcedBoxes.keySet());
        forcedList.sort((b1, b2) -> Integer.compare(b2.getWidth()*b2.getLength(), b1.getWidth()*b1.getLength()));
        for (Warehouse warehouse : warehouses) {
            //First check what boxes must be placed in certain trucks
            for (Box b : forcedList) {
                if (warehouse.boxes.contains(b)) {
                    Truck forcedTruck = forcedBoxes.get(b);
                if (forcedTruck.canFit(b)) {
                    placeBox(b, forcedTruck, warehouse);
                }
                else {
                    unplaceable.add(b);
                }
                } 
            }
            //now place other boxes in a greedy algorithm
            ArrayList<Box> toAdd = new ArrayList<>(warehouse.boxes);
            //Sort by biggest floor area taken up first; place biggest boxes first
            toAdd.sort((b1, b2) -> Integer.compare(b2.getWidth()*b2.getLength(), b1.getWidth()*b1.getLength()));
            for (Box b : toAdd) {
                //dont consider unshippable boxes
                if (!b.getShippable()) {
                    unplaceable.add(b);
                    continue;
                }
                if (unplaceable.contains(b)) {continue;}
                //find best truck based on which truck's available density is closest to the box's
                Truck bestTruck = null;
                double bestDifferential = 1000000;
                for (Truck t : warehouse.trucks) {
                    if (t.canFit(b)) {
                        double curDiff = getBoxDensity(b) - getTargetDensity(t);
                        //note target density includes all free  space including a random 1x1, so true target is lower
                        //thus weight boxes under the density better (skew it to be lower)
                        if (curDiff <= 0) {
                            curDiff = curDiff*(-0.8);
                        }
                        if (curDiff < bestDifferential) {
                            bestDifferential = curDiff;
                            bestTruck = t;
                        }
                    }
                }
                if (bestTruck == null) { //doesnt fit in any truck
                    unplaceable.add(b);
                }
                else {
                    placeBox(b, bestTruck, warehouse);
                }
            }
        }
    }

    private void placeBox(Box box, Truck truck, Warehouse warehouse) {
        int[] coord = findPlacement(box, truck);
        if (coord == null) {
            unplaceable.add(box);
            return;
        }

        truck.addBox(box);
        if (box.getInTruck() == truck) {
            warehouse.boxes.remove(box);
            box.setXPos(coord[0]);
            box.setYPos(coord[1]);
        }
    }

    //place at first valid position found, which is at the back of the truck (work back forward)
    private int[] findPlacement(Box b, Truck t) {
        boolean[][] grid = new boolean[t.getLength()][t.getWidth()]; //2d grid again
        for (Box p : t.getBoxes()) {
            int startR = p.getYPos();
            int startC = p.getXPos();
            int pRows = p.getLength();
            int pCols = p.getWidth();
            for (int r = startR; r < startR + pRows && r < t.getLength(); r++) {
                for (int c = startC; c < startC + pCols && c < t.getWidth(); c++) {
                    if (r >= 0 && c >= 0) {
                        grid[r][c] = true;
                    }
                }
            }
        }
        for (int r = 0; r <= t.getLength() - b.getLength(); r++) {
            for (int c = 0; c <= t.getWidth() - b.getWidth(); c++) {
                boolean fitsHere = true;
                for (int travY = 0; travY < b.getLength() && fitsHere; travY++) {
                    for (int travX = 0; travX < b.getWidth(); travX++) {
                        if (grid[r + travY][c + travX]) {
                            fitsHere = false;
                            break;
                        }
                    }
                }
                if (fitsHere) {
                    return new int[] {c, r};
                }
            }
        }
        return null;
    }

    public void forceBox(Truck truck, Box box) {
        forcedBoxes.put(box, truck);
    }

    private double getTargetDensity(Truck t) {
        int remainingSpace = t.getWidth()*t.getLength();
        for (Box b : t.getBoxes()) {
            remainingSpace -= b.getLength()*b.getWidth();
        }
        return ((double) t.getMaxWeight() - t.getWeight()) / remainingSpace;
    }
    private double getBoxDensity(Box b) {
        return ((double) b.getWeight()) / ((b.getLength())*(b.getWidth()));
    }
    public ArrayList<Warehouse> getWarehouses() {
        return receiving.getWarehouses();
    }
    public ArrayList<BoxType> getBoxTypes() {
        return new ArrayList<>(receiving.getTypes().values());
    }
    public Warehouse findWarehouse(int id) {
        for (Warehouse w : warehouses) {
            if (w.getId() == id) {
                return w;
            }
        }
        return null;
    }
    public Truck findTruck(String id) {
        for (Warehouse w : warehouses) {
            Truck truck = w.findTruck(id);
            if (truck != null) {
                return truck;
            }
        }
        return null;
    }
}
