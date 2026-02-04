package Programs.udp_protocol;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.*;
public class client_side_udp {
    public static void main(String[] args) throws IOException{
        Scanner sc = new Scanner(System.in);

        DatagramSocket ds = new DatagramSocket();
        InetAddress ip = InetAddress.getLocalHost();
        byte buf[] = null;

        while (true) {
            String inp = sc.nextLine();
            buf = inp.getBytes();

            DatagramPacket dpSend = new DatagramPacket(buf, buf.length, ip, 1234);

            ds.send(dpSend);
            if(inp.equals("bye"))
                break;
        }
    }
}
