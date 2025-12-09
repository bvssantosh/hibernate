package entity;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="stud1")
public class Student1Entity {
	@Id
	private String sid;
	@Column
	private String name;
	@Override
	public String toString() {
		return "Student1Entity [sid=" + sid + ", name=" + name + "]";
	}
	public String getSid() {
		return sid;
	}
	public void setSid(String sid) {
		this.sid = sid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public List<Marks1Entity> getL1() {
		return l1;
	}
	public void setL1(List<Marks1Entity> l1) {
		this.l1 = l1;
	}
	@OneToMany(mappedBy="ob")//if no mapped by students store marks and marks stores student which is not good (it will avoid unnecessary relations
	List<Marks1Entity> l1;
	

}
