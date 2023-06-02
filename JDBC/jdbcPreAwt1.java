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
	Button b1;
	Panel p;

	public XYZ()
	{
		try
		{
			p = new Panel();
			b1 = new Button("Display");

			add(p);
			p.add(b1);

			setSize(500,500);
			setVisible(true);

			Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
			con = DriverManager.getConnection("jdbc:ucanaccess://tybbacadb.accdb");

			b1.addActionListener(this);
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
				pstmt = con.prepareStatement("select * from tybbaca");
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
	}
}
class jdbcPreAwt1
{
	public static void main(String args[])
	{
		XYZ x = new XYZ();
	}
}