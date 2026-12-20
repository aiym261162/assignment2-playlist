# Assignment 2 – Playlist

## 1. Program Description

This project is a simple music playlist application written in Java. It contains three main classes: Artist, Song, and Playlist. The Artist class stores information about music artists, the Song class stores song information and tracks plays and likes, and the Playlist class manages a collection of songs. The same Song object can be added to different playlists. The project demonstrates object-oriented programming concepts such as encapsulation, immutability, association, and aggregation.

### UML Class Diagram

![UML Class Diagram](docs/classes.png)

## 2. How to Compile and Run

This project requires Java 17 or newer.

To compile all Java files:

```bash
javac -d out src/*.java
```

To run the main program:

```bash
java -cp out Main
```

To run the tests:

```bash
java -cp out LabTests
```

### Screenshots

**Main program output**

![Main output](docs/screenshots/main-output.png)

**LabTests – All tests passing**

![LabTests output](docs/screenshots/tests.png)

## 3. Object Relationships and Encapsulation

### Why may getArtist() return the object itself, while getSongs() must return a new array?

The getArtist() method can return the Artist object itself because the Artist class is immutable. Its fields are final and there are no setter methods, so its information cannot be changed after creation.

The getSongs() method must return a new array because arrays are mutable in Java. If it returned the original internal array, another part of the program could change the playlist by replacing or removing its elements. Returning a new array protects the internal data of the Playlist object.

### Why is the relationship between Playlist and Song an aggregation?

The relationship between Playlist and Song is aggregation because a Song can exist independently of a Playlist. A Song can also belong to multiple playlists at the same time. Removing a song from one playlist does not destroy the Song object.

### One Bug and How I Fixed It

One issue was removing a song from the playlist without leaving empty spaces between the remaining songs.

I fixed this by shifting all following songs one position to the left and setting the last used array cell to null. I also decreased the count by one.

This keeps the playlist organized and prevents an unused reference from remaining in the array.

## 4. AI Use Disclosure

I used ChatGPT as an AI assistance tool to understand the assignment requirements, learn Java concepts, and receive explanations and guidance while working on the project.

AI assistance was used during the development of the Artist, Song, Playlist, Main, and LabTests classes, including understanding the methods, validation rules, and testing logic. I also used it for guidance on the UML class diagram and README structure.

I reviewed the code and studied how the methods work so I can explain the project during the defense.