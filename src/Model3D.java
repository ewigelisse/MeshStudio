public class Model3D extends Asset{
    private int polygonCount = 0;
    private String fileFormat = "OBJ" ;
    public Model3D(String name, int polygonCount, String fileFormat) {
        super(name);
        setPolygonCount(polygonCount);
        setFileFormat(fileFormat);
    }
    public Model3D(String name) {
        super(name);
        setPolygonCount(polygonCount);
        setFileFormat(fileFormat);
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
        } else  {
            System.out.println("Error: Polygon count cannot be negative.");
        }
    }
    public final void setFileFormat(String fileFormat) {
        if ("OBJ".equals(fileFormat) ||
                "FBX".equals(fileFormat) ||
                "STL".equals(fileFormat)) {
            this.fileFormat = fileFormat;
        } else {
            System.out.println("Error: Unsupported file format.");
        }
    }
    @Override
    public void displayInfo() {
        System.out.println("Name: " + getName());
        System.out.println("Polygon count: " + polygonCount);
        System.out.println("File format: " + fileFormat);
    }
}
