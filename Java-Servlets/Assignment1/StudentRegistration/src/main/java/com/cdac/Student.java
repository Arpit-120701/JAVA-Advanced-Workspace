package com.cdac;

public class Student {
	
	public int sid;
	public String name;
	public String course;
	public int marks;  
	
	public Student() {};
	
	public Student(int sid, String name, String course, int marks)
	{
		this.sid= sid;
		this.name = name;
		this.course = course;
		this.marks = marks;
	}
	
	public String getName()
	{
		return name;  
	}
	public int getId()
	{
		return sid;  
	}

public String getCourse()
	{
		return course;  
	}

public int getMarks()
	{
		return marks;  
	}

public int setId(int sid)
{
	return this.sid = sid;
}

public String setName(String name)
{
	return this.name = name;
}

public String setCourse(String course)  
{
	return this.course = course;
}

public int setMarks(int marks) 
{
	return this.marks = marks;  
}

}
