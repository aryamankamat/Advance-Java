import java.io.*;
import java.lang.*;
import java.net.*;

public class client1
{
	public static void main(String args[])throws UnknownHostException
	{
		String str;

		try
		{
			Socket s = new Socket("localhost",1234);

			InputStream is = s.getInputStream();
			DataInputStream dis = new DataInputStream(is);

			OutputStream os = s.getOutputStream();
			DataOutputStream dos = new DataOutputStream(os);

			BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

			System.out.println("\n\n...I am Client...\n\n");
			System.out.print("Enter a message to sent: ");
			str = br.readLine();

			dos.writeUTF(str);

			System.out.println("\n\n...Message sent...\n\n");
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
}