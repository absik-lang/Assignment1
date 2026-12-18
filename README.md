# OOP Assignment 1: Classes and Objects

Student:Samatila Absattar
Group: MCS-2602
Barcode: 261459

Java console solution for Tasks 1–5. The program uses fixed-size arrays and no external libraries.

## Run

Requires JDK 8 or newer. From the repository root:

    javac -d out *.java
    java -cp out Main

The default run prints the six lockers, then accepts `put <student> <liters>`, `take <student>`, `where <student>`, `status`, `report`, and `exit`. Bag and locker sizes are validated; `put` selects the smallest free locker that fits, breaking ties by locker number.

Run the personalized Task 4 scenario for barcode `261459` with `java -cp out Main --task4 261459`. Run the 10 Task 5 checks with `java -cp out Main --self-test`.

and S8 are assigned. Final result: 4 of 6 lockers occupied; 100 l free; 110 l occupied volume (90 l in bags, 20 l empty).

## UML

`Main` uses `LockerRoom`, which manages an array of `Locker` objects. Each `Locker` stores its size and current `Student`; each `Student` stores a name and bag size. `Tests` checks the operations and reports expected versus actual values.
