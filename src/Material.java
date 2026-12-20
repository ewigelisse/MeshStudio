// REQUIREMENT 1, 2 – Inheritance: Material is-a Asset
public class Material extends Asset {
    private String color = "White";
    private double shininess = 0;

    // REQUIREMENT 3 – Overloading: constructor with different parameters
    public Material(String name, String color, double shininess) {
        super(name);
        setColor(color);
        setShininess(shininess);
        increaseTotalAssets();
    }

    public Material(String name) {
        super(name);
        increaseTotalAssets();
    }

    public String getColor() {
        return color;
    }

    public double getShininess() {
        return shininess;
    }

    public final void setColor(String color) {
        if (color != null && !color.isBlank()) {
            this.color = color;
        } else {
            throw new IllegalArgumentException("Color cannot be null or blank.");
        }
    }
    public final void setShininess(double shininess) {
        if (shininess >= 0.0 && shininess <= 100.0) {
            this.shininess = shininess;
        } else {
            throw new IllegalArgumentException("Shininess must be between 0 and 100.");
        }
    }
    // REQUIREMENT 3 – Overriding: displayInfo()
    @Override
    public void displayInfo() {
        System.out.println("Name: " + getName());
        System.out.println("Color: " + color);
        System.out.println("Shininess: " + shininess);
    }
}

