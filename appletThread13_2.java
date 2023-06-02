import java.io.*;
import java.lang.*;
import java.awt.*;
import java.awt.event.*;
import java.applet.*;
import java.util.*;

public class appletThread13_2 extends Applet implements ActionListener, Runnable
{
	Thread t;
	Button b1,b2;
	int y=500;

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
				if(y >= 0)
				{
					setBackground(Color.YELLOW);
					y = y - 10;
					repaint();
					t.sleep(100);
				}
				if(y == 0)
				{
					y = 500;
				}
			}
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
	public void paint(Graphics g)
	{
		g.setColor(Color.RED);
		g.fillOval(100,y,100,100);
	}
}