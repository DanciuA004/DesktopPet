# Yorkshire Terrier Desktop Pet

A small Java desktop pet featuring an animated Yorkshire Terrier. The pet appears in a transparent, always-on-top window and can move around the desktop.

![Yorkshire Terrier desktop pet](DesktopPet/src/main/resources/sprites/Idle/1.png)

## Features

- Animated idle and walking states.
- Random behaviour changes, with idle and walking durations of 3–12 seconds.
- Random direction changes while walking.
- Automatically turns around at the edges of the screen.
- Flips the sprite to face the direction it is travelling.

## Built with

- Java 17
- Maven
- Swing (desktop window and timers)

## Run the project

1. Open the project in your Java IDE.
2. Make sure a Java 17 JDK is configured.
3. Build the project with Maven (`mvn package`).
4. Run `com.virtual_pet.DesktopPet`.

Keep the sprite files in the project's resources directory so `SpriteLoader` can load them:

```text
src/main/resources/sprites/
├── Idle/
└── Walk/
```

## Project structure

```text
com.virtual_pet/
├── DesktopPet.java
├── core/        # Pet state and behaviour coordination
├── animation/   # Animation playback and sprite loading
├── movement/    # Desktop movement and direction
└── ui/          # Pet window and drawing panel
```

## Status

The basic autonomous pet loop is implemented. Mouse interactions and additional reactions can be added in future updates.
