public abstract class Asset {
    private String name = "Unknown";

    public Asset(String name) {
        setName(name);
        }
        public String getName() {
        return name;
    }
    public final void setName(String name) {
        if (name != null && !name.isBlank()) {
            this.name = name;
        } else  {
            System.out.println("Asset name cannot be null or blank.");
        }
    }
    public abstract void displayInfo();
}