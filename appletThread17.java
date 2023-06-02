import java.io.*;
import java.lang.*;
import java.awt.*;
import java.awt.event.*;
import java.applet.*;
import java.util.*;

public class appletThread17 extends Applet implements ActionListener, Runnable
{
	Thread t;
	Button b1,b2;
	Label l1,l2;
	int cnt = 0;

	public void init()
	{
		t = new Thread(this);
		b1 = new Button("Start");
		b2 = new Button("Stop");
		l1 = new Label("Counter starts here : ");
		l2 = new Label("");
	}
	public void start()
	{
		add(b1);
		add(b2);

		add(l1);
		add(l2);

		setSize(500,500);
		setVisible(true);

		b1.addActionListener(this);
		b2.addActionListener(this);

		l1.setBounds(100,100,100,100);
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
				l2.setText(""+cnt);
				l2.setBounds(100,200,100,100);
				t.sleep(100);
			}
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
}
