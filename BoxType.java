/**
 * Represents a category of boxes with specific dimensions.
 * Keeps track of the number of boxes currently using this type.
 */
public class BoxType {
    private int boxLength;
    private int boxWidth;
    private int boxHeight;
    private int typeCount;

    /**
     * Constructs a box type with the specified dimensions.
     * Initializes the type count to zero.
     * @param boxLength the length of the box type
     * @param boxWidth the width of the box type
     * @param boxHeight the height of the box type
     */
    public BoxType(int boxLength, int boxWidth, int boxHeight) {
        this.typeCount = 0;
        this.boxLength = boxLength;
        this.boxWidth = boxWidth;
        this.boxHeight = boxHeight;
    }
    public int getTypeCount() {
        return typeCount;
    }
    public int getLength() {
        return boxLength;
    }
    public int getWidth() {
        return boxWidth;
    }
    public int getHeight() {
        return boxHeight;
    }
    public void incrementTypeCount() {
        typeCount++;
    }
    public void decrementTypeCount() {
        if (typeCount > 0) typeCount--;
    }
}