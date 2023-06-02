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
			for(int i=1; i<=20; i++)
			{
				if(i % 2 == 0)
				{
					System.out.println("EVEN = "+ i);
					sleep(2000);
				}
				else
				{
					System.out.println("ODD = "+ i);
					sleep(2000);
				}
			}
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
}
class thread5
{
	public static void main(String args[])
	{
		XYZ x = new XYZ();
	}
}