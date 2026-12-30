# Desktop Pet 🐾

A small pixel-art desktop companion built with **Java, Swing, and Maven**. The pet appears in a transparent, borderless window near the bottom of the screen, moves horizontally, and plays a three-frame idle animation.

This is a personal learning project, built step by step to explore Java GUI programming and simple animation.

## Features

- Transparent, undecorated, always-on-top pet window
- 96 × 96 pixel sprite display
- Automatic left/right movement with screen-edge detection
- Direction reversal at the screen edges
- Three-frame idle animation (blinking and tail wagging)
- Separate Swing timers for movement and animation

> **Current behaviour:** The pet moves continuously while cycling through its idle frames. Walking sprites and idle/walking behaviour states are not implemented yet.

## Tech stack

- Java
- Swing (`JFrame`, `JPanel`, `Timer`)
- Maven
- `BufferedImage` and `ImageIO` for PNG sprites

## Project structure

```text
src/
└── main/
    ├── java/
    │   └── com/
    │       └── virtual_pet/
    │           ├── DesktopPet.java
    │           └── PetPanel.java
    └── resources/
        └── sprites/
            └── Idle/
                ├── 1.png
                ├── 2.png
                └── 3.png
pom.xml
README.md
```

## Getting started

### Requirements

- A JDK compatible with the version configured in `pom.xml`
- Apache Maven
- A desktop environment that supports Java Swing and window transparency

### Run

1. Clone or download the project.
2. Open the project in a Java IDE with Maven support.
3. Ensure the three PNG sprites exist at the paths shown above.
4. Run the `main` method in `com.virtual_pet.DesktopPet` from your IDE.

Alternatively, compile from the project root with:

```bash
mvn compile
```

The exact command-line launch configuration depends on the plugins configured in `pom.xml`.

## How it works

- **`DesktopPet`** creates and positions the transparent `JFrame`, loads sprite images, and starts timers.
- **`PetPanel`** draws the current sprite and advances its frame index when `nextFrame()` is called.
- **Movement timer:** updates the window's horizontal position every 50 ms, reversing direction at screen boundaries.
- **Animation timer:** advances the idle frame approximately every 250 ms, independently of movement.

## Roadmap

- [x] Display a transparent desktop pet
- [x] Move left and right across the screen
- [x] Reverse at screen edges
- [x] Load multiple idle sprites
- [x] Animate blinking and tail wagging
- [ ] Add walking sprites
- [ ] Introduce idle and walking states
- [ ] Pause and resume movement naturally
- [ ] Add random wandering behaviour
- [ ] Improve edge handling and multi-monitor support

## Notes

This is a work in progress. The current implementation uses screen dimensions from the default toolkit and may need adjustments for taskbars, display scaling, or multiple monitors.
