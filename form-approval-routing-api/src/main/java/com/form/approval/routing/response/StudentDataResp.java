/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class StudentDataResp {
	private long studentId;
	private String studentName;
	private String dob;
	private String gender;
	private String age;
	private String grade;
	private String school;
	private String specialEd;

	public StudentDataResp() {
	}

	public StudentDataResp(long studentId, String studentName, String dob, String gender, String age, String grade,
			String school, String specialEd) {
		this.studentId = studentId;
		this.studentName = studentName;
		this.dob = dob;
		this.gender = gender;
		this.age = age;
		this.grade = grade;
		this.school = school;
		this.specialEd = specialEd;
	}

	public long getStudentId() {
		return studentId;
	}

	public void setStudentId(long studentId) {
		this.studentId = studentId;
	}

	public String getStudentName() {
		return studentName;
	}

	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}

	public String getDob() {
		return dob;
	}

	public void setDob(String dob) {
		this.dob = dob;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getAge() {
		return age;
	}

	public void setAge(String age) {
		this.age = age;
	}

	public String getGrade() {
		return grade;
	}

	public void setGrade(String grade) {
		this.grade = grade;
	}

	public String getSchool() {
		return school;
	}

	public void setSchool(String school) {
		this.school = school;
	}

	public String getSpecialEd() {
		return specialEd;
	}

	public void setSpecialEd(String specialEd) {
		this.specialEd = specialEd;
	}

	@Override
	public String toString() {
		return "StudentDataResp [studentId=" + studentId + ", studentName=" + studentName + ", dob=" + dob + ", gender="
				+ gender + ", age=" + age + ", grade=" + grade + ", school=" + school + ", specialEd=" + specialEd
				+ "]";
	}

}
