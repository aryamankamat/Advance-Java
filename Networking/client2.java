import java.io.*;
import java.lang.*;
import java.net.*;

public class client2
{
	public static void main(String args[])
	{
		try
		{
			Socket s = new Socket("localhost",1234);

			InputStream is = s.getInputStream();
			DataInputStream dis = new DataInputStream(is);

			OutputStream os = s.getOutputStream();
			DataOutputStream dos = new DataOutputStream(os);

			BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

			System.out.println("\n\n...I am Client...\n\n");
			System.out.println("Enter the first number= ");
			String a = (br.readLine());
			System.out.println("Enter the second number= ");
			String b = (br.readLine());

			dos.writeUTF(a);
			dos.writeUTF(b);

			System.out.println("\n...Message sent...\n");
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
}