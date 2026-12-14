public class Main {
    public static void main(String[] args) {
        Model3D chair = new Model3D("Chair", 500, "OBJ");
        System.out.println("Chair Name: " + chair.getName());
        System.out.println("Chair Polygon Count: " + chair.getPolygonCount());
        System.out.println("Chair File Format: " + chair.getFileFormat());
        Texture wood = new Texture("Wood", 1024);
        System.out.println("Texture name: " + wood.getName());
        System.out.println("Resolution: " + wood.getResolution());
        Material gold = new Material("Gold", "Yellow", 80.0);
        System.out.println("Material name: " + gold.getName());
        System.out.println("Material color: " + gold.getColor());
        System.out.println("Material shininess: " + gold.getShininess());
        AssetLibrary library = new AssetLibrary();
        library.addAsset(chair);
        library.addAsset(wood);
        library.addAsset(gold);
    }
}
