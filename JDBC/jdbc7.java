import java.io.*;
import java.lang.*;
import java.sql.*;

class XYZ
{
	Connection con;
	Statement stmt;
	ResultSet rs;
	String sql;
	int rn,i;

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
	public void delete()
	{
		try
		{
			BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
			System.out.print("Enter the rollnumber to be deleted : ");
			rn = Integer.parseInt(br.readLine());

			sql = "delete * from tybbaca where rollno="+rn;
			stmt = con.createStatement();
			i = stmt.executeUpdate(sql);

			if(i > 0)
			{
				System.out.println("\n\n Data deleted successfully.\n\n");
			}
			else
			{
				System.out.println("\n\n Data not deleted.\n\n");
			}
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
			sql = "select * from tybbaca";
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
				System.out.println("\n Data not found.\n\n");
			}
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
}
class jdbc7
{
	public static void main(String args[])
	{
		XYZ x = new XYZ();
		x.delete();
		x.display();
	}
}