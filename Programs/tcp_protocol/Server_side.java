package Programs.tcp_protocol;
import java.net.*;
import java.io.*;

public class Server_side {
    Socket s = null;
    ServerSocket ss = null;
    DataInputStream in = null;

    public Server_side(int port){
        try{
            ss = new ServerSocket(port);
            System.out.println("Server Started");

            System.out.println("Waiting for a client");

            s = ss.accept();
            System.out.println("Client started");
            in = new DataInputStream(new BufferedInputStream(s.getInputStream()));

            String m = "";

            while (!m.equals("Over")) {
                try{
                    m = in.readUTF();
                    System.out.println(m);
                }
                catch(IOException i){
                    System.out.println(i);
                }
            }
            System.out.println("Closing connection");
            s.close();
            in.close();
        }
        catch(IOException i){
            System.out.println(i);
        }
    }
    public static void main(String[] args) {
        Server_side s = new Server_side(6000);
    }
}
