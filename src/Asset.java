public abstract class Asset {
    private String name = "Unknown";
    private static int totalAssets = 0;

    public Asset(String name) {
        setName(name);
        totalAssets++;
        }
        public String getName() {
        return name;
    }
    public static int getTotalAssets(){
        return totalAssets;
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
