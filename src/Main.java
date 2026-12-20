import java.util.Scanner;
import java.util.InputMismatchException;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AssetLibrary library = new AssetLibrary();
        boolean running = true;
        while (running) {
            System.out.println("\n----- MESHSTUDIO MENU -----");
            System.out.println("1. Add Model3D");
            System.out.println("2. Add Texture");
            System.out.println("3. Add Material");
            System.out.println("4. Display All Assets");
            System.out.println("5. Search Asset");
            System.out.println("6. Remove Asset");
            System.out.println("7. Display Statistics");
            System.out.println("0. Exit");
            System.out.print("Select an option: ");

            try {
                int choice = scanner.nextInt();
                scanner.nextLine();
                switch (choice) {
                    case 1:
                        System.out.print("Enter Model3D name: ");
                        String modelName = scanner.nextLine();

                        System.out.print("Enter polygon count: ");
                        int polygonCount = scanner.nextInt();
                        scanner.nextLine();

                        System.out.print("Enter file format (OBJ/FBX/STL): ");
                        String fileFormat = scanner.nextLine();

                        library.addAsset(new Model3D(modelName, polygonCount, fileFormat));
                        break;
                    case 2:
                        System.out.print("Enter Texture name: ");
                        String textureName = scanner.nextLine();

                        System.out.print("Enter resolution (e.g. 1024): ");
                        int resolution = scanner.nextInt();
                        scanner.nextLine();

                        library.addAsset(new Texture(textureName, resolution));
                        break;
                    case 3:
                        System.out.print("Enter Material name: ");
                        String materialName = scanner.nextLine();

                        System.out.print("Enter color: ");
                        String color = scanner.nextLine();

                        System.out.print("Enter shininess (0-100): ");
                        double shininess = scanner.nextDouble();
                        scanner.nextLine();

                        library.addAsset(new Material(materialName, color, shininess));
                        break;
                    case 4:
                        library.displayAllAssets();
                        break;
                    case 5:
                        System.out.print("Enter asset name to search: ");
                        String searchName = scanner.nextLine();
                        System.out.print("Ignore case? (true/false): ");
                        boolean ignoreCase = scanner.nextBoolean();
                        scanner.nextLine();
                        Asset found = library.searchAsset(searchName, ignoreCase);
                        if (found != null) {
                            found.displayInfo();
                        } else {
                            System.out.println("Asset not found.");
                        }
                        break;
                    case 6:
                        System.out.print("Enter asset name to remove: ");
                        String removeName = scanner.nextLine();
                        if (library.removeAsset(removeName)) {
                            System.out.println("Asset removed successfully.");
                        } else {
                            System.out.println("Asset not found.");
                        }
                        break;
                    case 7:
                        System.out.println("Assets in library: " + library.getAssetCount());
                        System.out.println("Total assets created: " + Asset.getTotalAssets());
                        break;
                    case 0:
                        running = false;
                        System.out.println("Exiting...");
                        break;
                    default:
                        System.out.println("Invalid choice");
                }
            }
            catch (InputMismatchException e) {
                System.out.println("Wrong input");
                scanner.nextLine();
            }
            catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage() + " Asset was not added.");
            }
        } scanner.close();
    }
}
