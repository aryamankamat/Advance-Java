import java.io.*;
import java.lang.*;
import java.sql.*;

class XYZ
{
	Connection con;
	CallableStatement cstmt;
	ResultSet rs;
	int rn;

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
			cstmt = con.prepareCall("select * from tybbaca where rollno=?");

			BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
			System.out.print("Enter a rollnumber : ");
			rn = Integer.parseInt(br.readLine());

			cstmt.setInt(1,rn);
			rs = cstmt.executeQuery();

			if(rs.next())
			{
				System.out.println("ROLLNO \t NAME \t MARKS");

				do
				{
					System.out.println(rs.getInt("rollno")+"\t"+rs.getString("name")+"\t"+rs.getInt("marks"));
				}while(rs.next());
			}
			else
			{
				System.out.println("Data not found...");
			}
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}

}
class jdbcCal2
{
	public static void main(String args[])
	{
		XYZ x = new XYZ();
		x.display();
	}
}