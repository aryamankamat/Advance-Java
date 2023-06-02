import java.io.*;
import java.lang.*;
import java.awt.*;
import java.awt.event.*;
import java.applet.*;
import java.util.*;

public class appletThread10 extends Applet implements ActionListener, Runnable
{
	Thread t;
	Button b1,b2;
	Boolean red, yellow, green;

	public void init()
	{
		t = new Thread(this);
		b1 = new Button("Start");
		b2 = new Button("Stop");
	}
	public void start()
	{
		add(b1);
		add(b2);

		setSize(500,500);
		setVisible(true);

		b1.addActionListener(this);
		b2.addActionListener(this);

		red = true;
	}
	public void actionPerformed(ActionEvent ae)
	{
		Object ob = ae.getSource();

		if(ob == b1)
		{
			t.start();
		}
		else if(ob == b2)
		{
			t.stop();
		}
	}
	public void run()
	{
		try
		{
			while(true)
			{
				if(red == true)
				{
					red = false;
					yellow = true;
					green = false;
				}
				else if(yellow == true)
				{
					red = false;
					yellow = false;
					green = true;
				}
				else if(green == true)
				{
					red = true;
					yellow = false;
					green = false;
				}

				repaint();
				t.sleep(1000);
			}
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}

	public void paint(Graphics g)
	{
		if(red == true)
		{
			g.setColor(Color.RED);
			g.fillOval(100,100,100,100);
		}
		else if(yellow == true)
		{
			g.setColor(Color.YELLOW);
			g.fillOval(100,200,100,100);
		}
		else if(green == true)
		{
			g.setColor(Color.GREEN);
			g.fillOval(100,300,100,100);
		}
	}
}