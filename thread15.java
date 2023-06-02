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
					System.out.print((char)(i+96));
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
class thread15
{
	public static void main(String args[])
	{
		XYZ x = new XYZ();
	}
}