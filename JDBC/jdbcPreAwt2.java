import java.io.*;
import java.lang.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

class XYZ extends Frame implements ActionListener
{
	Connection con;
	PreparedStatement pstmt;
	ResultSet rs;
	Button b1,b2;
	Panel p;
	TextField tf;
	Label l;
	int rn;

	public XYZ()
	{
		p = new Panel();

		tf = new TextField(30);
		l = new Label("Enter the roll number : ");

		b1 = new Button("Display");
		b2 = new Button("Clear");

		add(p);

		p.add(l);
		p.add(tf);

		p.add(b1);
		p.add(b2);

		setSize(500,500);
		setVisible(true);

		try
		{
			Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
			con = DriverManager.getConnection("jdbc:ucanaccess://tybbacadb.accdb");

			b1.addActionListener(this);
			b2.addActionListener(this);
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
	public void actionPerformed(ActionEvent ae)
	{
		Object ob = ae.getSource();

		if(ob == b1)
		{
			try
			{
				pstmt = con.prepareStatement("select * from tybbaca where rollno=?");

				rn = Integer.parseInt(tf.getText());
				pstmt.setInt(1,rn);

				rs = pstmt.executeQuery();

				if(rs.next())
				{
					System.out.println("ROLL \t NAME \t MARKS");

					do
					{
						System.out.println(rs.getInt("rollno")+"\t"+rs.getString("name")+"\t"+rs.getInt("marks"));
					}while(rs.next());
				}
				else
				{
					System.out.println("No data found...");
				}
			}
			catch(Exception e)
			{
				System.out.println(e);
			}
		}
		else if(ob == b2)
		{
			tf.setText("");
			tf.requestFocus();
		}
	}
}
class jdbcPreAwt2
{
	public static void main(String args[])
	{
		XYZ x = new XYZ();
	}
}