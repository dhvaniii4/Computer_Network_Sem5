package Programs.udp_protocol;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;

public class server_side_udp {
    public static void main(String[] args) throws IOException{
        DatagramSocket ds = new DatagramSocket(1234);
        byte[] recieve = new byte[65535];

        DatagramPacket DpReceive = null;
        while (true) {
            DpReceive = new DatagramPacket(recieve, recieve.length);
            ds.receive(DpReceive);
            System.out.println("Client: "+ data(recieve));

            if(data(recieve).toString().equals("bye")){
                System.out.println("Client sent bye.....EXITING");
                break;
            }
            recieve = new byte[65535];
        }
    }
    public static StringBuilder data(byte[] a)
    {
        if (a == null)
            return null;
        StringBuilder ret = new StringBuilder();
        int i = 0;
        while (a[i] != 0)
        {
            ret.append((char) a[i]);
            i++;
        }
        return ret;
    }
}
