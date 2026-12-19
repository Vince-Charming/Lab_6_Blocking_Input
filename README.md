# Lab 06: Blocking Input

Four small programs that keep prompting until the user enters valid numbers.

Java coursework from my university programming class.

## Programs

- **`Main`**: Celsius to Fahrenheit converter.
- **`FuelCosts`**: Reads gallons in the tank, miles per gallon and price per gallon, then prints the cost to drive 100 miles and the maximum range.
- **`HighorLow`**: Guessing game: guess a number from 1 to 10 and find out whether the guess was high, low or exact.
- **`RectangleInfo`**: Reads a width and height, then prints the area, perimeter and diagonal.

## Run it

Needs a JDK (compiled and tested with JDK 25) and nothing else. From the repository root:

```bash
javac -d out src/*.java
java -cp out Main
```

Replace `Main` with any class listed above to run a different program.

## Notes

- Each program is its own `main`; run whichever class you want.
