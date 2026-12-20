# Assignment 2 — Playlist

## Project Overview

This project is a simple music playlist management system written in Java. It allows users to create artists and songs, organize songs into playlists, and track the number of plays and likes. The project demonstrates object-oriented programming concepts such as encapsulation, object relationships, constructors, and methods. It also includes tests for normal, boundary, and invalid inputs.

## Project Structure

```text
assignment2-playlist/
├── src/
│   ├── Artist.java
│   ├── Song.java
│   ├── Playlist.java
│   ├── Main.java
│   └── LabTests.java
├── docs/
│   ├── classes.png
│   └── screenshots/
│       ├── main1.png
│       ├── main2.png
│       └── tests.png
├── README.md
└── .gitignore
```

## UML Class Diagram

The UML class diagram shows the structure of the three main classes: `Artist`, `Song`, and `Playlist`.

![UML Class Diagram](docs/classes.png)

## How to Compile and Run

Make sure Java 17 or a newer version is installed.

Compile the project:

```bash
javac -d out src/*.java
```

Run the main program:

```bash
java -cp out Main
```

Run the tests:

```bash
java -cp out LabTests
```

## Screenshots

### Main Program

The following screenshots show the program output, including invalid input handling, playlist reports, shared songs, moving and removing songs, and the array copy demonstration.

![Main output — part 1](docs/screenshots/main1.png)

![Main output — part 2](docs/screenshots/main2.png)

### Test Results

The screenshot below shows the results of the tests. All tests passed successfully.

![Test results](docs/screenshots/tests.png)

## Design Questions

### 1. Why can `getArtist()` return the original object, but `getSongs()` must return a new array?

The `Artist` class is immutable because its fields are final and it does not have setter methods. Therefore, returning the original Artist object is safe.

However, returning the original `songs` array would allow external code to modify the playlist directly. For this reason, `getSongs()` creates and returns a new array containing the same Song objects.

### 2. Why is the relationship between Playlist and Song aggregation?

A Song can exist independently of a Playlist and can be added to more than one playlist. Deleting a playlist does not mean that its songs should be deleted. Therefore, the relationship is aggregation.

### 3. Describe one bug you encountered and how you fixed it.

While testing the `Song` class, I encountered an issue with the `duration()` method. I checked the formatting and corrected it so that the duration is displayed in the required `m:ss` format, including two digits for seconds.

## AI Usage

I used ChatGPT to help me understand the assignment requirements, clarify some Java concepts, review parts of my code, and find and fix errors during development. I also used it to help prepare and check the test cases. I ran the program and tests in IntelliJ IDEA and checked the results myself.