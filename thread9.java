import java.io.*;
import java.lang.*;

class XYZ extends Thread
{
	public XYZ()
	{
		super();
		start();
	}
	public void run()
	{
		try
		{
			BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

			System.out.print("Enter the start number : ");
			int k = Integer.parseInt(br.readLine());
			System.out.print("Enter the end number : ");
			int n = Integer.parseInt(br.readLine());

			System.out.println("\n Numbers are displayed below: ");

			for(int i =k; i<=n; i++)
			{
				System.out.println(i);
				sleep(2000);
			}

		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
}
class thread9
{
	public static void main(String args[])
	{
		XYZ x = new XYZ();
	}
}