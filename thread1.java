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
			for(int i=1; i<=10; i++)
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
class thread1
{
	public static void main(String args[])
	{
		XYZ x = new XYZ();
	}
}