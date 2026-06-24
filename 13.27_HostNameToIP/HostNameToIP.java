import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Scanner;

public class HostNameToIP {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a host name: ");
        String hostName = input.nextLine();

        try {
            InetAddress address = InetAddress.getByName(hostName);
            System.out.println("IP address: " + address.getHostAddress());
        } catch (UnknownHostException ex) {
            System.out.println("Unknown host: " + hostName);
        }

        input.close();
    }
}