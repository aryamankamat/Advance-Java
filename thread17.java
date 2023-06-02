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
			for(int i=1; i<=5; i++)
			{
				for(int j=1; j<=i; j++)
				{
					System.out.print((i*j)+"\t");
					sleep(2000);
				}
				System.out.println();
			}
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
}
class thread17
{
	public static void main(String args[])
	{
		XYZ x = new XYZ();
	}
}