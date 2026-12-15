package com.dcl.functionalinterface;

public class Employee {

	private Integer eid;
	
	private String name;
	
	private String job;
	
	private Double sal;
	
	private Integer dno;

	public Employee(Integer eid, String name, String job, Double sal, Integer dno) {
		super();
		this.eid = eid;
		this.name = name;
		this.job = job;
		this.sal = sal;
		this.dno = dno;
	}

	public Integer getEid() {
		return eid;
	}

	public void setEid(Integer eid) {
		this.eid = eid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getJob() {
		return job;
	}

	public void setJob(String job) {
		this.job = job;
	}

	public Double getSal() {
		return sal;
	}

	public void setSal(Double sal) {
		this.sal = sal;
	}

	public Integer getDno() {
		return dno;
	}

	public void setDno(Integer dno) {
		this.dno = dno;
	}

	@Override
	public String toString() {
		return "Employee [eid=" + eid + ", name=" + name + ", job=" + job + ", sal=" + sal + ", dno=" + dno + "]";
	}
	
	
}
