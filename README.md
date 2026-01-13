# Rock, Paper, Scissors

A console application that simulates the Rock, Paper, Scissors game.

## Requirements

- Java 17 or higher
- Maven 3.6 or higher (optional, if you don't use the precompiled JAR)

## Execution

### Option 1: Run with Docker (recommended)

```bash
# Build the Docker image
docker build -t tiktaktoe .

# Run the container
docker run -it tiktaktoe
```

### Option 2: Run the precompiled JAR

```bash
java -jar target/tiktaktoe-1.0-SNAPSHOT.jar
```

### Option 3: Run with Maven

```bash
mvn exec:java -Dexec.mainClass="org.wata.example.Main"
```

### Option 4: Compile and run

```bash
# Compile
mvn clean package

# Run
java -jar target/tiktaktoe-1.0-SNAPSHOT.jar
```

## Applying changes to pom.xml

When you make changes to the `pom.xml` file, follow these steps:

### In IntelliJ IDEA:
1. Right-click on the project
2. Select **Maven** > **Reload project**

### In the terminal:
```bash
mvn clean install
```

## Project Structure

The project follows hexagonal architecture with the following layers:

- **domain**: Business logic (Player, Move, Result, etc.)
- **application**: Use cases and game management (GameManager, GameRenderer)
- **infrastructure**: External adapters (ConsoleInputReader, ConsoleWriter)
- **config**: Game configuration (GameConfig)

## How it works

The application simulates 100 rounds of Rock, Paper, Scissors between two players:

- **Random Player**: Makes random moves
- **Paper Player**: Always plays paper

At the end, it displays complete statistics and the winner.

## Customization

You can modify the number of rounds by editing the `GameConfig.java` file:

```java
public static final int TOTAL_ROUNDS = 100; // Change this value
```

## Notes

- This project is configured to use Java 17
- The project uses the name "tiktaktoe" but implements the Rock, Paper, Scissors game
- All dependencies are downloaded automatically with Maven

