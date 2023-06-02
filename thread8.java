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
			for(char i = 'A'; i<='Z'; i++)
			{
				System.out.println(i);
				sleep(3000);
			}
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
}
class thread8
{
	public static void main(String args[])
	{
		XYZ x = new XYZ();
	}
}