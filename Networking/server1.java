import java.io.*;
import java.lang.*;
import java.net.*;

public class server1
{
	public static void main(String args[]) throws UnknownHostException
	{
		try
		{
			ServerSocket ss = new ServerSocket(1234);
			Socket s = ss.accept();

			InputStream is = s.getInputStream();
			DataInputStream dis = new DataInputStream(is);

			OutputStream os = s.getOutputStream();
			DataOutputStream dos = new DataOutputStream(os);

			System.out.println("\n\n...I am Server...\n\n");

			String x = dis.readUTF();
			System.out.println("Client message: "+x);
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
}