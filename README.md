# Master Admission Programs

Client-server Java application that simulates a university's master's program admission system. It stores available master's programs in a SQLite database, generates candidates with ranked program options, exposes program data to clients over TCP sockets, and exports candidate data to JSON.

## Features

- **Relational data layer** — creates and populates a SQLite database (`programe_master.db`) with available master's programs (faculty code, program name, number of available places) via JDBC.
- **Client-server architecture** — a multithreaded `Server` listens on a TCP socket and returns the list of programs matching a given faculty code; a `Client` connects, sends a faculty code, and receives the matching programs.
- **JSON export** — serializes candidates and their ranked program options to `candidati.json` using the `org.json` library.
- **Sorting & filtering with Streams** — programs are ranked by number of available places (`Comparable`); candidates are filtered and sorted using the Java Streams API.

## Project Structure

| Class          | Responsibility                                                                 |
|----------------|----------------------------------------------------------------------------------|
| `Main`         | Entry point; seeds the database, generates candidates, orchestrates client/server |
| `Server`       | `Thread` that listens on port `2939`, queries the DB, and returns serialized results |
| `Client`       | `Thread` that connects to the server, sends a faculty code, and displays the response |
| `ProgramMaster`| Represents a master's program (`codProgram`, `codFacultate`, `denumire`, `nrLocuri`); `Comparable` + `Serializable` |
| `Candidat`     | Represents a candidate (`nume`, list of `Optiune`); `Comparable` |
| `Optiune`      | Represents a candidate's ranked choice (`codProgram`, `punctaj`)                 |

## How It Works

1. `Main.scriere_BD()` creates the `ProgrameMaster` table (if it doesn't exist) and inserts 10 randomly generated programs.
2. `Main` generates 5 random candidates, each with a random number of ranked program options, and writes them to `candidati.json`.
3. `Main.citireBD()` reads all programs back from the database, sorts them by number of available places, and prints them.
4. Candidates with 3 or more options are filtered and sorted alphabetically, then printed.
5. A `Server` thread starts, listening for a client connection.
6. A `Client` thread connects, sends a faculty code (read from stdin), and receives/prints the list of matching programs sent back by the server as a serialized object.

## Requirements

- Java 8+
- [org.json](https://mvnrepository.com/artifact/org.json/json) library
- SQLite JDBC driver ([xerial/sqlite-jdbc](https://github.com/xerial/sqlite-jdbc))

## Running

```bash
javac -cp ".;json-<version>.jar;sqlite-jdbc-<version>.jar" *.java
java  -cp ".;json-<version>.jar;sqlite-jdbc-<version>.jar" Main
```

> On Linux/macOS, replace `;` with `:` in the classpath.

When prompted, enter a faculty code (e.g. `CSIE`, `FABBV`, `FABIZ`, `CIG`, `REI`, `BT`, `MK`) to query the available master's programs for that faculty.

## Technologies

Java, JDBC, SQLite, TCP Sockets, Multithreading, Java Streams API, JSON serialization
