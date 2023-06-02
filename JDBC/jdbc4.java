import java.io.*;
import java.lang.*;
import java.sql.*;

class XYZ
{
	Connection con;
	Statement stmt;
	ResultSet rs;
	String sql, nm;

	public XYZ()
	{
		try
		{
			Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
			con = DriverManager.getConnection("jdbc:ucanaccess://tybbacadb.accdb");
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
	public void display()
	{
		try
		{
			BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

			System.out.println("Enter the name of a student : ");
			nm = br.readLine();

			sql = "select * from tybbaca where name='"+nm+"'";
			stmt = con.createStatement();
			rs = stmt.executeQuery(sql);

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
				System.out.println("No data found");
			}
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
}
class jdbc4
{
	public static void main(String args[])
	{
		XYZ x = new XYZ();
		x.display();
	}
}