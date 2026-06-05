# Client-Server Messenger

A simple client-server messaging application built in Java using TCP sockets and I/O streams. Demonstrates low-level network communication, stream wrapping, and buffered I/O — without any external libraries.

## How It Works

The server listens on port `1234` for an incoming client connection. Once connected, the client sends messages line by line; the server echoes back an acknowledgment (`MSG Received`) for each. Either side can terminate the session by sending `BYE`.

```
Client                          Server
  |                               |
  |------- "Hello" -------------> |  prints: Client: Hello
  |<------ "MSG Received" ------- |  
  |                               |
  |------- "BYE" ---------------> |  prints: Client: BYE
  |<------ "MSG Received" ------- |
  |                               |
[session ends]              [waits for next client]
```

## Project Structure

```
src/
├── client/
│   └── Client.java       # Connects to server, sends keyboard input
└── server/
    └── Server.java       # Listens on port 1234, handles one client at a time
```

## Key Concepts

| Concept | What it does here |
|---|---|
| `ServerSocket` | Listens on port 1234; blocks until a client connects |
| `Socket` | Represents the two-way connection between client and server |
| `InputStreamReader` / `OutputStreamWriter` | Bridge between raw byte streams and character streams |
| `BufferedReader` / `BufferedWriter` | Wrap the above; `flush()` is called manually on each message |
| `readLine()` | Blocks until a full line (terminated by `\n`) is received |

## Running the App

**Prerequisites:** Java 8+

**1. Compile**
```bash
javac -d out src/server/Server.java src/client/Client.java
```

**2. Start the server** (Terminal 1)
```bash
java -cp out server.Server
```
The server will block at `serverSocket.accept()` until a client connects.

**3. Start the client** (Terminal 2)
```bash
java -cp out client.Client
```

**4. Type messages** in the client terminal. The server prints each message and replies with `MSG Received`. Type `BYE` to end the session — the server will then wait for the next client.

## Limitations & Possible Extensions

- **Sequential only** — the server handles one client at a time. Supporting concurrent clients would require threading (`Thread` per client or an `ExecutorService`).
- **Fixed acknowledgment** — the server always replies `MSG Received`. A natural extension is to relay messages between multiple connected clients (a chat room).
- **No error recovery** — if the client disconnects unexpectedly, the server catches the `IOException` and loops back to `accept()`.
- **localhost only** — replace `"localhost"` in `Client.java` with the server's IP to run across machines on the same network.