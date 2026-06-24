# Distributed Systems Group Assignment — Java Networking Problems

This README explains what each program does, the Java networking concept it
demonstrates, and exactly how to compile and run it. Each problem lives in
its own folder, numbered to match the textbook question.

```
distributed_group_work\
  13.27_HostNameToIP\
  13.28_URLContentReader\
  13.29_PingPong\
  13.30_MathServerUDP\
  13.31_OnlineDictionary\
  13.32_HTMLCrawler\
  13.33_UppercaseEcho\
```

---

## General requirements

- **Java JDK** installed and added to your PATH (check with `java -version`
  and `javac -version` in a terminal).
- All commands below are run from **inside each problem's folder**, using
  PowerShell (VS Code's default terminal on Windows).
- For any program with both a Server and a Client file, you need **two
  terminals open at the same time**: run the server first, then the client.

---

## 13.27 — Host Name to IP Address

**What it does:** Asks the user for a host name (like `www.google.com`) and
looks up its IP address.

**Concept demonstrated:** DNS resolution using `InetAddress.getByName()`,
which performs the same lookup your browser does behind the scenes before
it can connect to a website.

**How to run:**
```powershell
javac HostNameToIP.java
java HostNameToIP
```
Then type a host name when prompted (e.g. `www.google.com`).

---

## 13.28 — URL Content Reader

**What it does:** Connects to `buyya.com` and prints the raw HTML of the
page to the console.

**Concept demonstrated:** Reading content from a website using `java.net.URL`
and `openStream()`, treating a web page like any other input stream of text.

**How to run:**
```powershell
javac URLContentReader.java
java URLContentReader
```
No input needed — it runs and prints the page source automatically.

---

## 13.29 — Ping-Pong Client/Server

**What it does:** A client sends a message to a server. If the message is
exactly `"ping"`, the server replies `"pong"`. Any other message is
silently ignored.

**Concept demonstrated:** Basic TCP socket communication — a server that
listens for connections (`ServerSocket`) and a client that connects to it
(`Socket`), exchanging a single request/response.

**How to run (two terminals):**

Terminal 1 (server):
```powershell
javac PingPongServer.java
java PingPongServer
```

Terminal 2 (client):
```powershell
javac PingPongClient.java
java PingPongClient
```
Type `ping` when prompted to get `pong` back. Try any other word to see it
get dropped with no reply.

---

## 13.30 — Math Server (UDP version)

**What it does:** A client sends a simple math expression like `5 + 3`, and
the server computes and returns the result.

**Concept demonstrated:** The same idea as a typical TCP math server, but
rewritten using **UDP** (`DatagramSocket`/`DatagramPacket`) instead of TCP.
UDP has no persistent connection — every message is sent as a standalone
packet, and the server reads the sender's address directly off the
received packet to know where to send the reply.

**How to run (two terminals):**

Terminal 1 (server):
```powershell
javac MathServerUDP.java
java MathServerUDP
```

Terminal 2 (client):
```powershell
javac MathClientUDP.java
java MathClientUDP
```
Type an expression with spaces between each part, e.g. `5 + 3` or `10 * 2`.

---

## 13.31 — Online Dictionary Application

**What it does:** A client sends a word to the server, and the server
replies with its meaning. Includes a 250-word dictionary file covering
CS/networking terms, general vocabulary, and slang.

**Concept demonstrated:** Building an "indexed" lookup service. Instead of
scanning the dictionary file line-by-line for every search (which gets
slower as the file grows), the server loads all words into a `HashMap`
once at startup. This gives near-instant (O(1) average) lookups regardless
of how large the dictionary gets — which is what the question means by
"maintain indexing to enhance performance and scalability."

**How to run (two terminals):**

Terminal 1 (server) — **must be run from inside this folder**, since it
loads `dictionary.txt` using a relative path:
```powershell
javac DictionaryServer.java
java DictionaryServer
```

Terminal 2 (client):
```powershell
javac DictionaryClient.java
java DictionaryClient
```
Type any word from `dictionary.txt` (e.g. `tcp`, `rizz`, `nocap`). Words
not in the file return `"Word not found."`

---

## 13.32 — Simple HTML Crawler

**What it does:** Connects to a web page and extracts every hyperlink
(`href="..."`) found in the raw HTML.

**Concept demonstrated:** Using `URLConnection` (a more configurable
alternative to the basic `URL.openStream()` used in 13.28) to fetch a page,
then using a regular expression to search the HTML text and pull out all
hyperlink targets — the basic building block of how a web crawler discovers
new pages to visit.

**How to run:**
```powershell
javac HTMLCrawler.java
java HTMLCrawler
```
No input needed. Prints every link found plus a total count. Note: the
target page (`buyya.com`) is frame-based and has very few direct `href`
links — pointing the crawler at `buyya.com/menu.html` instead gives a more
meaningful list of links to demo.

---

## 13.33 — Uppercase Echo Server

**What it does:** A client sends a message to the server, and the server
sends the exact same message back fully converted to uppercase.

**Concept demonstrated:** The simplest possible request/response pattern
over a TCP socket — same connection style as 13.29, just with a different
(and even simpler) operation applied to the message on the server side.

**How to run (two terminals):**

Terminal 1 (server):
```powershell
javac UppercaseServer.java
java UppercaseServer
```

Terminal 2 (client):
```powershell
javac UppercaseClient.java
java UppercaseClient
```
Type any message — it comes back fully uppercased.

---

## Quick troubleshooting notes

- **"No subject alternative DNS name matching..."** — happens when a site's
  SSL certificate doesn't cover the exact subdomain used in the URL (e.g.
  `www.buyya.com` vs `buyya.com`). Fix by dropping the `www.` prefix, or
  using `http://` instead of `https://` if the issue persists.
- **Two terminals are required** for any problem with a Server and a Client
  file — always start the Server first, then the Client.
- **"Address already in use" error on the server** — means a previous run
  of that server is still occupying port 8000. Close the old terminal/
  process, or wait a few seconds and try again.
