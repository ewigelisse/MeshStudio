public class MeshStudioTest {
        public static void main(String[] args) {
            AssetLibrary library = new AssetLibrary();

            System.out.println("Initial total: " + Asset.getTotalAssets());

            Model3D chair = new Model3D("Chair", 500, "OBJ");
            Texture wood = new Texture("Wood", 1024);
            Material gold = new Material("Gold", "Yellow", 80.0);

            library.addAsset(chair);
            library.addAsset(wood);
            library.addAsset(gold);

            System.out.println("Total created: " + Asset.getTotalAssets());
            System.out.println("Library count: " + library.getAssetCount());

            library.removeAsset("Wood");

            System.out.println("--- AFTER REMOVAL ---");
            System.out.println("Total created: " + Asset.getTotalAssets());
            System.out.println("Library count: " + library.getAssetCount());

            Material silver = new Material("Silver");

            System.out.println("--- NEW ASSET OUTSIDE LIBRARY ---");
            System.out.println("Total created: " + Asset.getTotalAssets());
            System.out.println("Library count: " + library.getAssetCount());

            System.out.println("--- SEARCH (overloaded method) ---");
            Asset found = library.searchAsset("gold");
            if (found != null) {
                found.displayInfo();
            }
        }
}