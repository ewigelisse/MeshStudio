// REQUIREMENT 1, 2 – Inheritance: Texture is-a Asset
public class Texture extends Asset {
    private int resolution = 1024;

    public Texture(String name, int resolution) {
        super(name);
        setResolution(resolution);
        increaseTotalAssets();
    }

    public int getResolution() {
        return resolution;
    }

    public final void setResolution(int resolution) {
        if (resolution > 0) {
            this.resolution = resolution;
        } else {
            throw new IllegalArgumentException("Resolution must be positive.");
        }
    }

    // REQUIREMENT 3 – Overriding: displayInfo()
    @Override
    public void displayInfo() {
        System.out.println("Name: " + getName());
        System.out.println("Resolution: " + resolution);
    }
}