# Assignment 2 - Playlist

## 1. About the program

This program is a simple music playlist system written in Java.
It has three main classes: Artist, Song and Playlist.
The program allows users to add, remove, move, play and like songs.
It also shows the total playlist duration and the most played song.
The project demonstrates encapsulation, aggregation and association.

### UML Class Diagram

![Class Diagram](docs/classes.png)

## 2. How to compile and run

Requirements: Java 17 or newer.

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

### Main output

![Main Output 1](docs/screenshots/main1.png)

![Main Output 2](docs/screenshots/main2.png)

### Test results

![Test Results](docs/screenshots/tests.png)

Passed: 10
Failed: 0

## 3. Encapsulation and Defensive Copy

The getArtist() method can return the original Artist object
because Artist is immutable. All its fields are final,
and it has no setters.

The getSongs() method must return a new array because
arrays are mutable. If we return the original array,
someone can change the playlist directly.

A defensive copy protects the original array.
However, both arrays contain references to the same Song objects.

## 4. Aggregation and Bug Fix

### Aggregation

The relationship between Playlist and Song is aggregation
because a song can exist without a playlist.
The same Song object can also belong to several playlists.
Removing a song from one playlist does not destroy the object.

### Bug Fix

I had a mistake in the likeRate() method in the Song class.
I used the wrong condition to check the number of plays.
I fixed it by returning 0.0 when plays is equal to zero.
Otherwise, I return (double) likes / plays.

## 5. AI Use

I used ChatGPT to understand Java concepts, check my code,
find bugs and get step-by-step guidance.

ChatGPT helped me with LabTests.