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
			for(int i=-10; i<=10; i++)
			{
				if(i > 0)
				{
					System.out.println("POS = "+i);
					sleep(3000);
				}
				else
				{
					System.out.println("NEG = "+i);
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
class thread7
{
	public static void main(String args[])
	{
		XYZ x = new XYZ();
	}
}