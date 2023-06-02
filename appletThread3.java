import java.io.*;
import java.lang.*;
import java.awt.*;
import java.awt.event.*;
import java.applet.*;

public class appletThread3 extends Applet implements ActionListener, Runnable
{
	Button b1,b2;
	Label l1,l2,l3;
	TextField t1,t2,t3;
	Thread t;
	Panel p;
	int i=0, n =0,k=0;

	public void init()
	{
		p = new Panel();
		t = new Thread(this);
		b1 = new Button("Start");
		b2 = new Button("Stop");
		l1 = new Label("Enter start number : ");
		l2 = new Label("Enter end number : ");
		l3 = new Label("Result : ");
		t1 = new TextField(30);
		t2 = new TextField(30);
		t3 = new TextField(30);
	}
	public void start()
	{
		add(p);

		p.add(l1);
		p.add(t1);

		p.add(l2);
		p.add(t2);

		p.add(l3);
		p.add(t3);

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
		else if(ob == b2)
		{
			t.stop();
		}
	}
	public void run()
	{
		try
		{
			i = Integer.parseInt(t1.getText());
			n = Integer.parseInt(t2.getText());

			for(k = i; k<=n; k++)
			{
				//System.out.println("\t\t"+k);
				t3.setEchoChar((char)(k));
				t.sleep(2000);
			}
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
}