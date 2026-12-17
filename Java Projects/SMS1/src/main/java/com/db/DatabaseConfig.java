package com.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DatabaseConfig {
	Connection con;
	PreparedStatement ps;
	public DatabaseConfig()
	{
		try
		{ Class.forName("com.mysql.cj.jdbc.Driver");
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306/campus","root","saqib5a");
		}
		catch(Exception r) {
			r.printStackTrace();
		}

}


public Connection getConnection()
{	return con;
}

public ResultSet  logincheck(String user, String pass)
{
try {
ps=con.prepareStatement("select * from student where sname=? and spassword=?");
ps.setString(1, user);
ps.setString(2, pass);
ResultSet rs= ps.executeQuery();
return rs;
}
catch(Exception r) {
	r.printStackTrace();
}
return null;
	
}
public boolean insertdata(String name,String pass)
{
	try
	{
		ps=con.prepareStatement("insert into student values(?,?)");
		ps.setString(1, name);
		ps.setString(2, pass);
		int rows=ps.executeUpdate();
		return rows>0;
	}
	catch(Exception e) {}
	return false;
}
public  void update()
{
	try
	{
		
	}
	catch(Exception e)
	{}

}
public void changepassword(String user,String pass)

{

try {
ps=con.prepareStatement("update set set password1=? where user1=?");
ps.setString(1, pass);
ps.setString(2, user);
ps.execute();
}
catch(Exception r) {
	System.out.println(r);
}
}
public ResultSet  checklogin(String user, String pass)
{
try {
ps=con.prepareStatement("select aname,apassword from admin where aname=? and apassword=?");
ps.setString(1, user);
ps.setString(2, pass);
ResultSet rs= ps.executeQuery();
return rs;
}
catch(Exception r) {
	r.printStackTrace();
}
return null;
	
}
public boolean insertdetail(String name,String pass)
{
	try
	{
		ps=con.prepareStatement("insert into admin values(?,?)");
		ps.setString(1, name);
		ps.setString(2, pass);
		int rows=ps.executeUpdate();
		return rows>0;
	}
	catch(Exception e) {}
	return false;
}
public  void updatedetails()
{
	try
	{
		
	}
	catch(Exception e)
	{}

}
public void changepassworddetails(String user,String pass)

{

try {
ps=con.prepareStatement("update set set password1=? where user1=?");
ps.setString(1, pass);
ps.setString(2, user);
ps.execute();
}
catch(Exception r) {
	System.out.println(r);
}
}
}