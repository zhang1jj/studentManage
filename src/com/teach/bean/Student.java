package com.teach.bean;

public class Student {

	private int id;
	private String name;
	private String className;
	private String gender;
	private float credit;

	public Student() {
	}

	public Student(int id, String name, String className, String gender, float credit) {
		this.id = id;
		this.name = name;
		this.className = className;
		this.gender = gender;
		this.credit = credit;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getClassName() {
		return className;
	}

	public void setClassName(String className) {
		this.className = className;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public float getCredit() {
		return credit;
	}

	public void setCredit(float credit) {
		this.credit = credit;
	}
}
