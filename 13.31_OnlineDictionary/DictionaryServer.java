import java.net.ServerSocket;
import java.net.Socket;
import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class DictionaryServer {
    // The index: HashMap gives O(1) average lookup, unlike scanning the file line by line.
    private static Map<String, String> index = new HashMap<>();

    public static void main(String[] args) {
        loadDictionary("dictionary.txt");

        try (ServerSocket serverSocket = new ServerSocket(8000)) {
            System.out.println("Dictionary server started on port 8000...");

            while (true) {
                Socket socket = serverSocket.accept();
                System.out.println("Client connected: " + socket.getInetAddress());

                BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

                String word = in.readLine();
                System.out.println("Lookup request: " + word);

                String meaning = (word != null)
                    ? index.getOrDefault(word.toLowerCase().trim(), "Word not found.")
                    : "Word not found.";

                out.println(meaning);
                socket.close();
            }
        } catch (IOException ex) {
            System.out.println("Server error: " + ex.getMessage());
        }
    }

    // Builds the in-memory index once at startup, so every lookup afterward is O(1).
    private static void loadDictionary(String filename) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(":", 2);
                if (parts.length == 2) {
                    index.put(parts[0].toLowerCase().trim(), parts[1].trim());
                }
            }
            System.out.println("Loaded " + index.size() + " words into index.");
        } catch (IOException ex) {
            System.out.println("Could not load dictionary file: " + ex.getMessage());
        }
    }
}