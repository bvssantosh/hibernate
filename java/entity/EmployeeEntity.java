package entity;
import java.util.Date;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="Employee1")


@AllArgsConstructor
@NoArgsConstructor
@ToString
public class EmployeeEntity {
	public String getEid() {
		return eid;
	}
	@Override
	public String toString() {
		return "EmployeeEntity [eid=" + eid + ", fname=" + fname + ", lname=" + lname + ", dob=" + dob + "]";
	}
	public void setEid(String eid) {
		this.eid = eid;
	}
	public String getFname() {
		return fname;
	}
	public void setFname(String fname) {
		this.fname = fname;
	}
	public String getLname() {
		return lname;
	}
	public void setLname(String lname) {
		this.lname = lname;
	}
	public Date getDob() {
		return dob;
	}
	public void setDob(Date dob) {
		this.dob = dob;
	}
	@Id
	private String eid;
	@Column
	private String fname;
	private String lname;
	private Date dob;
	
	
}
