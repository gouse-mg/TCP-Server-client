import java.net.*;
import java.net.InetAddress.*;
import java.io.*;

class s{
    public static void main() throws Exception{
        ServerSocket ser_socket = new ServerSocket(9876);
        System.out.println("Server is running!");
        System.out.println("Waiting for client!");

        Socket client_socket = ser_socket.accept();
        System.out.println("Client connected!");
        BufferedReader  ip = new BufferedReader(new InputStreamReader(client_socket.getInputStream()));
        PrintWriter op = new PrintWriter(client_socket.getOutputStream(),true);
        String msg_from_client = ip.readLine();
        BufferedReader fr = new BufferedReader(new FileReader(msg_from_client));


        System.out.println(msg_from_client);
        String msg_to_cl = fr.readLine();
        op.println(msg_to_cl);

        
}
}