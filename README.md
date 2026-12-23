
# Assignment 2 - Playlist

## Project Description

This project is a simple music playlist application written in Java.
It contains three main classes: Artist, Song, and Playlist.
Users can add songs, play songs, like songs, remove songs, and change their order.
The project demonstrates encapsulation and object relationships.

## UML Class Diagram

![Class Diagram](docs/classes.png)

## Compile and Run

Compile:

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

![Main](docs/screenshots/main.png)

### Tests

![Tests](docs/screenshots/tests.png)

## Encapsulation

getArtist() can return the original Artist object because Artist is immutable.

getSongs() returns a new array because the original array must be protected from external changes.

## Aggregation

Playlist and Song have an aggregation relationship because a song can exist without a playlist. The same song can belong to different playlists.

## Bug and Solution

[Describe a real bug you encountered and how you fixed it.]

## AI Usage

I used ChatGPT to help prepare the Java classes, test cases, UML diagram, and README. I also use it to understand and review the code.
