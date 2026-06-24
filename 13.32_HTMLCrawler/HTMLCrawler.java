import java.net.URL;
import java.net.URLConnection;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class HTMLCrawler {
    public static void main(String[] args) {
        String targetUrl = "http://buyya.com/menu.html";

        try {
            URL url = new URL(targetUrl);
            URLConnection connection = url.openConnection();
            connection.connect();

            BufferedReader in = new BufferedReader(
                new InputStreamReader(connection.getInputStream()));

            StringBuilder html = new StringBuilder();
            String line;
            while ((line = in.readLine()) != null) {
                html.append(line).append("\n");
            }
            in.close();

            System.out.println("Hyperlinks found on " + targetUrl + ":\n");

            // Regex looks for href="..." or href='...' attributes
            Pattern pattern = Pattern.compile("href\\s*=\\s*[\"']([^\"']+)[\"']", Pattern.CASE_INSENSITIVE);
            Matcher matcher = pattern.matcher(html.toString());

            int count = 0;
            while (matcher.find()) {
                System.out.println(matcher.group(1));
                count++;
            }

            System.out.println("\nTotal links found: " + count);

        } catch (IOException ex) {
            System.out.println("Error connecting to URL: " + ex.getMessage());
        }
    }
}