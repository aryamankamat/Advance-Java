import java.io.*;
import java.lang.*;
import java.sql.*;

class XYZ
{
	Connection con;
	PreparedStatement pstmt;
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
			pstmt = con.prepareStatement("select * from tybbaca where rollno=?");

			BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
			System.out.print("Enter the roll number = ");
			rn = Integer.parseInt(br.readLine());

			pstmt.setInt(1,rn);
			rs = pstmt.executeQuery();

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
				System.out.println("No data found...");
			}
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}

}
class jdbcPre2
{
	public static void main(String args[])
	{
		XYZ x = new XYZ();
		x.display();
	}
}