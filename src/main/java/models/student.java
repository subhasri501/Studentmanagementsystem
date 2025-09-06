package models;

public class student {
	private long StudentId;
	private String StudentName;
	private String Studentemail;
	private String StudentBranch;
	private String StudentSection;
	private long StudentMobilenumber;
	private boolean gender;
	public long getStudentId() {
		return StudentId;
	}
	public void setStudentId(long studentId) {
		StudentId = studentId;
	}
	public String getStudentName() {
		return StudentName;
	}
	public void setStudentName(String studentName) {
		StudentName = studentName;
	}
	public String getStudentemail() {
		return Studentemail;
	}
	public void setStudentemail(String studentemail) {
		Studentemail = studentemail;
	}
	public String getStudentBranch() {
		return StudentBranch;
	}
	public void setStudentBranch(String studentBranch) {
		StudentBranch = studentBranch;
	}
	public String getStudentSection() {
		return StudentSection;
	}
	public void setStudentSection(String studentSection) {
		StudentSection = studentSection;
	}
	public long getStudentMobilenumber() {
		return StudentMobilenumber;
	}
	public void setStudentMobilenumber(long studentMobilenumber) {
		StudentMobilenumber = studentMobilenumber;
	}
	public boolean getGender() {
		return gender;
	}
		
	public void setGender(boolean gender) {
		this.gender = gender;
	}
	public student(long studentId, String studentName, String studentemail, String studentBranch, String studentSection,
			long studentMobilenumber, boolean gender) {
		super();
		StudentId = studentId;
		StudentName = studentName;
		Studentemail = studentemail;
		StudentBranch = studentBranch;
		StudentSection = studentSection;
		StudentMobilenumber = studentMobilenumber;
		this.gender = gender;
	}
	public student() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "student [StudentId=" + StudentId + ", StudentName=" + StudentName + ", Studentemail=" + Studentemail
				+ ", StudentBranch=" + StudentBranch + ", StudentSection=" + StudentSection + ", StudentMobilenumber="
				+ StudentMobilenumber + ", gender=" + gender + ", getStudentId()=" + getStudentId()
				+ ", getStudentName()=" + getStudentName() + ", getStudentemail()=" + getStudentemail()
				+ ", getStudentBranch()=" + getStudentBranch() + ", getStudentSection()=" + getStudentSection()
				+ ", getStudentMobilenumber()=" + getStudentMobilenumber() + ", getGender()=" + getGender()
				+ ", getClass()=" + getClass() + ", hashCode()=" + hashCode() + ", toString()=" + super.toString()
				+ "]";
	}
	
	
	
}
