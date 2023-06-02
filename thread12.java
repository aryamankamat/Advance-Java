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
					if(i % 2 == 0)
					{
						System.out.print("#");
						sleep(2000);
					}
					else
					{
						System.out.print("*");
						sleep(2000);
					}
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
class thread12
{
	public static void main(String args[])
	{
		XYZ x = new XYZ();
	}
}