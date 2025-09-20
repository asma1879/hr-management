package com.hrapp.hr_management.model;

import jakarta.persistence.*;

@Entity
@Table(name = "EMPLOYEES")
public class Employee {

	@Id

    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "emp_seq")
    @SequenceGenerator(name = "emp_seq", sequenceName = "EMP_SEQ", allocationSize = 1)
	private Long id;
	private String firstname;
	private String lastname;
	private String title;
	private String division;
	private String building;
	private String room;

	public Employee() {
	}

	public Employee(Long id, String firstname, String lastname, String title, String division, String building,
			String room) {
		this.id = id;
		this.firstname = firstname;
		this.lastname = lastname;
		this.title = title;
		this.division = division;
		this.building = building;
		this.room = room;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getFirstname() {
		return firstname;
	}

	public void setFirstname(String firstname) {
		this.firstname = firstname;
	}

	public String getLastname() {
		return lastname;
	}

	public void setLastname(String lastname) {
		this.lastname = lastname;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDivision() {
		return division;
	}

	public void setDivision(String division) {
		this.division = division;
	}

	public String getBuilding() {
		return building;
	}

	public void setBuilding(String building) {
		this.building = building;
	}

	public String getRoom() {
		return room;
	}

	public void setRoom(String room) {
		this.room = room;
	}

}
