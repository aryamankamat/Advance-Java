import java.io.*;
import java.lang.*;
import java.awt.*;
import java.awt.event.*;
import java.applet.*;

public class appletTesting2 extends Applet implements ActionListener
{
	Button b1;

	public void init()
	{
		b1 = new Button("click me");
	}
	public void start()
	{
		add(b1);
		setSize(500,500);
		setVisible(true);

		b1.addActionListener(this);
	}
	public void actionPerformed(ActionEvent ae)
	{
		Object ob = ae.getSource();

		if(ob == b1)
		{
			System.out.println("ICCS");
		}
	}
}