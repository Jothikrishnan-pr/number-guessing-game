@echo off
if not exist out mkdir out
javac -d out src\NumberGuessingGame.java && java -cp out NumberGuessingGame
pause
