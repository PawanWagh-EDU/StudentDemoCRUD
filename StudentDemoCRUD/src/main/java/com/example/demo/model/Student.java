package com.example.demo.model;

public class Student {

		private Integer id;
		private String name;
		private String course;
		private String div;
		private Float marks;
		private String teacherName;
		
		
		public Student(Integer id, String name, String course, String div, Float marks, String teacherName) {
			super();
			this.id = id;
			this.name = name;
			this.course = course;
			this.div = div;
			this.marks = marks;
			this.teacherName = teacherName;
		}

		public Student() {
			super();
			// TODO Auto-generated constructor stub
		}

		public Integer getId() {
			return id;
		}

		public void setId(Integer id) {
			this.id = id;
		}

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public String getCourse() {
			return course;
		}

		public void setCourse(String course) {
			this.course = course;
		}

		public String getDiv() {
			return div;
		}

		public void setDiv(String div) {
			this.div = div;
		}

		public Float getMarks() {
			return marks;
		}

		public void setMarks(Float marks) {
			this.marks = marks;
		}

		public String getTeacherName() {
			return teacherName;
		}

		public void setTeacherName(String teacherName) {
			this.teacherName = teacherName;
		}

		@Override
		public String toString() {
			return "Student [id=" + id + ", name=" + name + ", course=" + course + ", div=" + div + ", marks=" + marks
					+ ", TeacherName=" + teacherName + "]";
		}

}
