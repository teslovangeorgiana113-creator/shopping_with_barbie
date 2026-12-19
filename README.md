# Shopping With Barbie

A single-player 2D shopping game built with **Java Swing and AWT**, featuring original hand-drawn artwork, collectible items, and inventory-based challenges.

Created as an individual Object-Oriented Programming course project at the Technical University of Cluj-Napoca.

## The Game

Help Barbie complete her shopping trip before the two-minute timer runs out.

Explore the store, collect the required clothing, accessories, makeup, and perfumes, then reach the cash register. Inventory space is limited, and collecting a duplicate item temporarily stops your movement.

When the inventory becomes full, find the money upgrade to increase its capacity and continue shopping.

## Features

- Keyboard-controlled movement and animated character sprites.
- Tile-based map with collision detection.
- Collectible items across six categories.
- Inventory screen with alphabetically sorted items.
- Duplicate-item detection and movement penalties.
- Limited inventory capacity and a collectible upgrade.
- Countdown timer and checkout validation.
- Instructions, win/lose screens, and game restart.
- Background music and action-specific sound effects.
- Original 2D artwork drawn on a tablet.

## Controls

| Input | Action |
| --- | --- |
| W / A / S / D | Move |
| I | Open inventory |
| Mouse click on the inventory's X button | Close inventory |
| Enter | Start the game or restart after winning/losing |

Items are collected by walking into them. Approach the cash register after collecting all required items to finish the game.

## Technologies

- **Java**
- **Swing** for the application window and interface
- **AWT / Graphics2D** for drawing and input handling
- **Java Sound API** for music and sound effects
- **IntelliJ IDEA** for development

No external Java libraries are required.

## Running in IntelliJ IDEA

1. Clone or download this repository.
2. Open the repository folder in IntelliJ IDEA.
3. Configure a Java Development Kit (JDK) in **File → Project Structure → Project**.
4. Right-click `src` and select **Mark Directory as → Sources Root**.
5. Right-click `res` and select **Mark Directory as → Resources Root**.
6. Mark `src/maps` as an additional **Resources Root**, keeping `map1.txt` inside it.
7. Run the `main` method in `src/main/Main.java`.

The project was configured with OpenJDK 25 in the supplied IntelliJ project settings.

The resource roots are important: images and sounds are loaded from the classpath, and the map is loaded as `/maps/map1.txt`.

If IntelliJ changes the resource-root prefix for `src/maps`, ensure the file is available at `maps/map1.txt` on the runtime classpath. Alternatively, use the command-line instructions below.

## Running from Windows PowerShell

Install a JDK and make sure `java` and `javac` are available in your terminal.

From the repository root, compile the source files:

```powershell
New-Item -ItemType Directory -Force out | Out-Null
$sources = Get-ChildItem -Path src -Recurse -Filter *.java |
    Select-Object -ExpandProperty FullName
javac -encoding UTF-8 -d out $sources
```

Start the game:

```powershell
java -cp "out;res;src" main.Main
```

The classpath includes `src` because the map file is stored in `src/maps`.

## Code Organization

| Package | Responsibility |
| --- | --- |
| `main` | Application entry point, game loop, input, collisions, and audio |
| `entity` | Entity base class and player behaviour |
| `object` | Collectible items, inventory upgrade, and object management |
| `tile` | Map loading and tile rendering |
| `interfaces` | Contracts for collectible and collidable objects |
| `exceptions` | Custom exceptions for inventory rules and checkout validation |

The project applies inheritance, interfaces, polymorphism, collections, and exception handling to game mechanics.

## Development and Credits

Developed by **Alexandra-Georgiana Teslovan**.

The project started from a Java 2D game tutorial used to learn the foundations of tile rendering, movement, and collision handling:

[Java 2D game tutorial and playlist](https://youtu.be/om59cwR7psI?list=PL_QPQmz5C6WUF-pOQDsbsKbaBZqXj4qSq)

The shopping concept, game-specific rules, interface adaptations, and original hand-drawn artwork were developed for this project.

This is an unofficial educational fan project and is not affiliated with or endorsed by Mattel.
