# MeshStudio — 3D Asset Management System

## Project Information

- Student Name: Muhterem Hoser
- Student ID: 1007587
- University: International Balkan University
- Course: Object-Oriented Programming
- Project Topic: 3D Asset Management System
- Programming Language: Java
- GitHub Repository: https://github.com/ewigelisse/MeshStudio.git

## Project Overview

MeshStudio is a console-based Java application for managing digital assets used in 3D modeling.

Users can add, view, search for and remove 3D models, textures and materials. They can also view statistics about their assets.

The application focuses on organizing asset information without modifying the original 3D files. It was developed using Object-Oriented Programming (OOP) principles.

## Features

- Add 3D models, textures and materials
- Display all assets
- Search assets by name
- Support case-sensitive and case-insensitive searches
- Remove assets from the library
- Display asset statistics
- Validate user input
- Handle invalid menu selections

## Class Structure

| Class | Responsibility |
|-------|----------------|
| `Asset` | Abstract parent class that defines common asset properties and methods. |
| `Model3D` | Represents a 3D model with a polygon count and file format. |
| `Texture` | Represents a texture with a resolution value. |
| `Material` | Represents a material with color and shininess properties. |
| `AssetLibrary` | Stores and manages assets using an ArrayList. |
| `Main` | Handles user input and displays the console menu. |
| `MeshStudioTest` | Tests the main functionalities of the application. |


## System Architecture

MeshStudio uses an abstract class called `Asset` as the base class for `Model3D`, `Texture` and `Material` (inheritance). These subclasses share common properties and methods, but each overrides `displayInfo()` to show its own details.

`AssetLibrary` stores different types of assets in a single `ArrayList<Asset>`. The relationship between `AssetLibrary` and `Asset` is an association of the aggregation type: assets are created outside the library and passed in with `addAsset()`, so they can exist independently of the library.

`Main` and `MeshStudioTest` have dependency relationships with `AssetLibrary`, `Asset`, `Model3D`, `Texture` and `Material`. They create these objects as local variables inside `main()` and call their methods, but they do not store them as fields.

There is no composition in this design, because no class creates and fully controls the lifetime of another class's objects.

These relationships work together as follows: when the user selects an option, `Main` creates the asset object and passes it to `AssetLibrary`. When the assets are displayed, `AssetLibrary` calls `displayInfo()` on each `Asset`, and the JVM runs the correct subclass version at runtime.

This design supports code reuse, encapsulation and runtime polymorphism.

## OOP concepts

- Encapsulation: Private fields are accessed and modified using getters and setters.
- Inheritance: Model3D, Texture and Material inherit from the Asset class.
- Abstraction: The abstract Asset class defines shared properties and declares the abstract displayInfo() method.
- Polymorphism: The same displayInfo() method behaves differently depending on the asset type.
- Method Overloading: searchAsset() can be called with different sets of parameters.
- Method Overriding: Each subclass overrides displayInfo() to show its own details.
- Aggregation: AssetLibrary stores assets that can exist independently of the library.
- Dependency: Main and MeshStudioTest use the other classes only as local variables inside main().
- Static Members: The static variable totalAssets keeps track of how many assets have been created.
- Collections: An ArrayList<Asset> allows different types of assets to be stored together.

## How to Run

### Requirements

- Java Development Kit (JDK) 11 or newer (the code uses String.isBlank())

### Compile

Open a terminal in the project root directory and run:

```bash
javac -d out src/*.java
```

### Run the Application

```bash
java -cp out Main
```

### Run the Tests

```bash
java -cp out MeshStudioTest
```

## Example Usage

The following example shows how to search for a material named Gold using a case-insensitive search.

```text
Select an option: 5
Enter asset name to search: gold
Ignore case? (true/false): true

Name: Gold
Color: Yellow
Shininess: 80.0
```

## Testing

The MeshStudioTest class demonstrates the following operations:

- Creating different types of assets
- Adding assets to the library
- Removing assets
- Checking the total number of created assets
- Checking the current library size

## UML Diagrams

- [UML Class Diagram](UML/UML_Diagram.pdf)
- [UML Class Diagram with Dependencies](UML/UML_WithDependency.pdf)
  UML_Diagram.pdf is the main class diagram. UML_WithDependency.pdf is an extended version that also shows the dependency relationships of Main and MeshStudioTest.