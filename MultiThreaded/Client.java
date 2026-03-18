package MultiThreaded;


import java.net.Socket;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
//testing git
public class Client {



    public static void main(String arfs[]){
        int port=8180;
        String serverAddress="localhost";
        try{
            Socket socket= new Socket(serverAddress, port);

            PrintWriter toServer=new PrintWriter(socket.getOutputStream(), true);
            BufferedReader fromServer=new BufferedReader(new InputStreamReader(socket.getInputStream()));
            toServer.println("Hello from client...");
            String response=fromServer.readLine();
            System.out.println("Message from server : "+response);
            fromServer.close(); 
            toServer.close();
            socket.close();
        }catch(Exception e){
            e.printStackTrace();
        }

    }
    
}
