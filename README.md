# MeshStudio — 3D Asset Management System

MeshStudio is a console-based Java application for creating, categorizing,
managing and analyzing 3D asset information (3D models, textures and materials)
using Object-Oriented Programming principles.

> MeshStudio does not edit real 3D files. It manages the *information* about
> 3D assets with an OOP design.

## Planned class structure

| Class          | Responsibility                              |
|----------------|---------------------------------------------|
| `Asset`        | Abstract parent class with shared properties |
| `Model3D`      | Manages 3D models (extends `Asset`)         |
| `Texture`      | Manages texture information (extends `Asset`) |
| `Material`     | Defines materials assigned to 3D models     |
| `AssetLibrary` | Stores and manages assets (`ArrayList<Asset>`) |
| `Main`         | Console menu and application entry point    |

## OOP concepts covered

Encapsulation · Inheritance · Abstract classes & methods · Method overloading ·
Method overriding · Runtime polymorphism · Collections (`ArrayList`) ·
Static members

## How to run

```bash
javac -d out src/*.java
java -cp out Main
```

## Status

🚧 In development — Phase 1: `Model3D` class.
