import java.lang.*;
import java.io.*;
import java.awt.*;
import java.awt.event.*;
import java.applet.*;
import java.util.*;

public class appletThread18 extends Applet implements ActionListener, Runnable
{
	Thread t;
	Button b1,b2;
	Label l;
	int cnt=0;
	String str;

	public void init()
	{
		t = new Thread(this);
		b1 = new Button("Start");
		b2 = new Button("Rest");
		l = new Label("The Count starts here : ");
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

		l.setBounds(100,100,100,100);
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
			cnt = 0;
		}
	}
	public void run()
	{
		try
		{
			while(true)
			{
				cnt++;
				repaint();
				t.sleep(100);
			}
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
	public void paint(Graphics g)
	{
		str = ""+cnt;
		g.drawString(str,100,100);
	}
}