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
			for(int i= -10; i<=10; i++)
			{
				if(i > 0) //positive numbers
				{
					System.out.println(i);
					sleep(3000);
				}
			}
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
}
class thread6
{
	public static void main(String args[])
	{
		XYZ x = new XYZ();
	}
}