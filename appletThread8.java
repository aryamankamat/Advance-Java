import java.io.*;
import java.lang.*;
import java.awt.*;
import java.awt.event.*;
import java.applet.*;

//java.lang.NullPointerException
//        at java.awt.Container.addImpl(Container.java:1095)
//        at java.awt.Container.add(Container.java:419)
//        at appletThread8.start(appletThread8.java:22)
//        at sun.applet.AppletPanel.run(AppletPanel.java:475)
//        at java.lang.Thread.run(Thread.java:750)

public class appletThread8 extends Applet implements ActionListener, Runnable
{
	Thread t;
	Button b1,b2;
	String s1,s2;
	Panel p;

	public void init()
	{
		t = new Thread(this);
		b1 = new Button("Start");
		b1 = new Button("Stop");
		p = new Panel();
	}
	public void start()
	{
		add(p);
		p.add(b1);
		p.add(b2);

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
		else if (ob == b2)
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
				s1 = b1.getLabel();
				s2 = b2.getLabel();

				b1.setLabel(s2);
				b2.setLabel(s1);
				t.sleep(500);
			}
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
}