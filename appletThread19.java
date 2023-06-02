import java.io.*;
import java.lang.*;
import java.awt.*;
import java.awt.event.*;
import java.applet.*;

public class appletThread19 extends Applet implements ActionListener, Runnable
{
	Thread t;
	Button b1,b2;
	Label l;
	int x =0, y = 0, ans = 0;

	public void init()
	{
		t = new Thread(this);
		b1 = new Button("Start");
		b2 = new Button("Stop");
		l = new Label("Indira");
		int y = 200;
	}
	public void start()
	{
		add(b1);
		add(b2);

		add(l);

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
				if((x <= 200) && (y >= 0) && (ans == 0))
				{
					x = x + 10;
					y = y - 10;
					l.setBounds(x,y,100,100);
				}
				else if((x <= 400) && (y <= 200))
				{
					x = x + 10;
					y = y + 10;
					l.setBounds(x,y,100,100);
					ans = 1;
				}
				else if((x >= 200) && (y <= 400) && (ans == 1))
				{
					x = x - 10;
					y = y + 10;
					l.setBounds(x,y,100,100);
				}
				else if((x >= 0) && (y >= 200))
				{
					x = x - 10;
					y = y - 10;
					l.setBounds(x,y,100,100);
				}
				else
				{
					x = 0;
					y = 200;
					ans = 0;
				}

				t.sleep(100);
			}
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
}