import java.net.URL;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class URLContentReader {
    public static void main(String[] args) {
        try {
            URL url = new URL("http://www.buyya.com");
            BufferedReader in = new BufferedReader(
                new InputStreamReader(url.openStream()));

            String line;
            while ((line = in.readLine()) != null) {
                System.out.println(line);
            }

            in.close();
        } catch (IOException ex) {
            System.out.println("Error reading from URL: " + ex.getMessage());
        }
    }
}