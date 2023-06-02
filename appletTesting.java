import java.io.*;
import java.lang.*;
import java.awt.*;
import java.applet.*;

public class appletTesting extends Applet
{
	Button b1, b2;

	public void init()
	{
		b1 = new Button("ICCS");
		b2 = new Button("College");

		add(b1);
		add(b2);
	}
	public void start()
	{
		setSize(400,400);
		setVisible(true);
	}
}