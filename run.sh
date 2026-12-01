#!/bin/bash
mkdir -p out
javac -d out src/NumberGuessingGame.java && java -cp out NumberGuessingGame
