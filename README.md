# Number Guessing Game (Java, Console)

## Requirements
JDK 8 or newer (check with `javac -version`).

## Run
- Windows: double-click `run.bat` (or run it in a terminal)
- Mac/Linux: `./run.sh`

Or manually:
```
mkdir out
javac -d out src/NumberGuessingGame.java
java -cp out NumberGuessingGame
```

## Features
- Random number generated each round (java.util.Random)
- Input via Scanner, with validation (non-numbers / out-of-range don't use an attempt)
- Hints: "Too High!", "Too Low!", "Correct!"
- Attempt counter shown every turn
- Max attempts -> "You Lost!" and the number is revealed
- Play Again (yes/no)
- Score tracking: "Round X — guessed in Y attempts" + final summary
- Bonus difficulty levels: Easy (1-50, 10), Medium (1-100, 7), Hard (1-200, 5)
