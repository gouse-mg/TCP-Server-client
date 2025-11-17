import java.net.*;
import java.net.InetAddress;
import java.io.*;

class c{
    public static void main() throws Exception{
        Socket client_socket = new Socket("localhost",9876);
        BufferedReader ip = new BufferedReader(new InputStreamReader(client_socket.getInputStream()));
        PrintWriter op = new PrintWriter(client_socket.getOutputStream(),true);
        String msg_to_server = "1.txt";
        op.println(msg_to_server);
        String msg_from_server = ip.readLine();
        System.out.println(msg_from_server);

    }
    
}