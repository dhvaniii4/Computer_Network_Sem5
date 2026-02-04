package Programs.tcp_protocol;
import java.io.*;
import java.net.*;

public class Client_side{
    Socket s = null;
    DataInputStream in = null;
    DataOutputStream out = null;

    public Client_side(String addr, int port){
        try{
            s = new Socket(addr, port);
            System.out.println("Connected");

            in = new DataInputStream(System.in);
            out = new DataOutputStream(s.getOutputStream());
        }
        catch(UnknownHostException u){
            System.out.println(u);
            return;
        }
        catch(IOException i) {
            System.out.println(i);
            return;
        }
        String m = "";
        while (!m.equals("Over")) {
            try{
                m = in.readUTF();
                out.writeUTF(m);
            }
            catch(IOException i){
                System.out.println(i);
            }
        }

        try{
            in.close();
            out.close();
            s.close();
        }
        catch(IOException i){
            System.out.println(i);
        }
    }

    public static void main(String[] args){
        Client_side c = new Client_side("192.168.3.303", 6000);
    }
}