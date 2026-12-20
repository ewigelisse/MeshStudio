// REQUIREMENT 1, 2 – Inheritance: Model3D is-a Asset
public class Model3D extends Asset {
    private int polygonCount = 0;
    private String fileFormat = "OBJ";

    // REQUIREMENT 3 – Overloading: constructor with different parameters
    public Model3D(String name, int polygonCount, String fileFormat) {
        super(name);
        setPolygonCount(polygonCount);
        setFileFormat(fileFormat);
        increaseTotalAssets();
    }

    public Model3D(String name) {
        super(name);
        increaseTotalAssets();
    }

    public int getPolygonCount() {
        return polygonCount;
    }

    public String getFileFormat() {
        return fileFormat;
    }

    public final void setPolygonCount(int polygonCount) {
        if (polygonCount >= 0) {
            this.polygonCount = polygonCount;
        } else {
            throw new IllegalArgumentException("Polygon count cannot be negative.");
        }
    }

    public final void setFileFormat(String fileFormat) {
        if ("OBJ".equals(fileFormat) ||
                "FBX".equals(fileFormat) ||
                "STL".equals(fileFormat)) {
            this.fileFormat = fileFormat;
        } else {
            throw new IllegalArgumentException("Unsupported file format.");
        }
    }

    // REQUIREMENT 3 – Overriding: displayInfo()
    @Override
    public void displayInfo() {
        System.out.println("Name: " + getName());
        System.out.println("Polygon count: " + polygonCount);
        System.out.println("File format: " + fileFormat);
    }
}
