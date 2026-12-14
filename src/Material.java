public class Material extends Asset {
    private String color = "White";
    private double shininess = 0;

    public Material(String name, String color, double shininess) {
        super(name);
        setColor(color);
        setShininess(shininess);
    }

    public Material(String name) {
        super(name);
        setColor(color);
        setShininess(shininess);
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
            System.out.println("Error: Color cannot be null or blank.");
        }
    }
    public final void setShininess(double shininess) {
        if (shininess >= 0.0 && shininess <= 100.0) {
            this.shininess = shininess;
        } else {
            System.out.println("Error: Shininess must be between 0 and 100.");
        }
    }

    @Override
    public void displayInfo() {
        System.out.println("Name: " + getName());
        System.out.println("Color: " + color);
        System.out.println("Shininess: " + shininess);
    }
}

