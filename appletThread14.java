import java.io.*;
import java.lang.*;
import java.awt.*;
import java.awt.event.*;
import java.applet.*;
import java.util.*;

public class appletThread14 extends Applet implements ActionListener, Runnable
{
	Thread t;
	Button b1,b2;
	int y=0, ans = 0;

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
				if((y <= 500) && (ans == 0))
				{
					setBackground(Color.YELLOW);
					y = y + 10;
					repaint();
					t.sleep(100);

					if(y == 500)
					{
						ans = 1;
					}
				}
				else if((y >= 0) && (ans == 1))
				{
					setBackground(Color.PINK);
					y = y - 10;
					repaint();
					t.sleep(100);

					if(y == 0)
					{
						ans = 0;
					}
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

		Random r =  new Random();
		int r1 = r.nextInt(255);
		int g1 = r.nextInt(255);
		int b1 = r.nextInt(255);

		Color c = new Color(r1,g1,b1);

		g.setColor(c);
		g.fillOval(100,y,100,100);
	}
}
